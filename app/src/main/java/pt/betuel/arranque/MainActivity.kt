package pt.betuel.arranque


import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.SystemClock
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.checkSelfPermission
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState
import com.google.maps.android.compose.rememberUpdatedMarkerState
import kotlinx.coroutines.delay
import pt.betuel.arranque.ui.theme.ArranqueTheme
import androidx.activity.result.IntentSenderRequest
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationSettingsRequest


// Coordenadas de Palmela: latitude (norte/sul) e longitude (este/oeste).
// Fica fora das funções porque é só um valor fixo, não precisa de Compose.
val palmela = LatLng(38.5690, -8.9010)


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // a app desenha também atrás das barras do sistema
        setContent {
            ArranqueTheme {
                // O Scaffold calcula o espaço ocupado pelas barras e dá-o em innerPadding.
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Passamos esse espaço ao mapa, para ele não ficar por baixo das barras.
                    EcraMapa(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// Ecrã com o mapa centrado em Palmela e um marcador.
@Composable
fun EcraMapa(modifier: Modifier = Modifier) {

    // Contexto da app: o checkSelfPermission precisa dele para saber de que app se trata.
    val context = LocalContext.current
    val intent = Intent(context, ServicoCorrida::class.java)

    // Estado da permissão: true se a localização já foi dada.
    // "by" deixa usar o temPermissao como um boolean normal (sem .value).
    // "var" porque o valor vai mudar quando o utilizador responder à janela.
    var temPermissao by remember {
        mutableStateOf(
            checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    // Lançador do pedido de permissões.
    // O contrato diz ao Android: "quero pedir várias permissões de uma vez".
    // O bloco { resultado -> ... } é o callback: o Android corre-o mais tarde,
    // quando o utilizador responder à janela.
    val lancador = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { resultado ->
        // resultado é um Map: permissão -> foi dada (true/false).
        // "== true" converte o Boolean? (pode ser null) num Boolean.
        // Só a FINE conta: a localização aproximada não chega para uma corrida.
        temPermissao = resultado[Manifest.permission.ACCESS_FINE_LOCATION] == true
    }

    LaunchedEffect(Unit) {
        // Lista do que ainda falta pedir. Começa vazia.
        val emFalta = mutableListOf<String>()

        // Falta a localização? Junta-a à lista.
        if (!temPermissao) {
            emFalta.add(Manifest.permission.ACCESS_FINE_LOCATION)
            emFalta.add(Manifest.permission.ACCESS_COARSE_LOCATION)
        }

        // Faltam as notificações (só existem no Android 13+)? Junta-as também.
        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED
        ) {
            emFalta.add(Manifest.permission.POST_NOTIFICATIONS)
        }

        // Só abre a janela se faltar alguma coisa.
        if (emFalta.isNotEmpty()) {
            lancador.launch(emFalta.toTypedArray())
        }
    }

    // Posição ao abrir a app, só para pôr a câmara no utilizador antes de haver corrida.
    var posicaoInicial by remember {
        mutableStateOf<LatLng?>(null)
    }

    // Pede a posição uma vez quando há permissão (ao abrir, ou logo depois de ser dada).
    LaunchedEffect(temPermissao) {
        if (temPermissao) {
            val cliente = LocationServices.getFusedLocationProviderClient(context)
            cliente.getCurrentLocation(
                Priority.PRIORITY_HIGH_ACCURACY,
                null
            ).addOnSuccessListener { location ->
                // Callback: corre mais tarde, quando a posição chegar (pode vir null).
                if (location != null) {
                    posicaoInicial = LatLng(
                        location.latitude,
                        location.longitude
                    )
                }
            }
        }
    }

    // Pontos da corrida, por ordem; é o que a Polyline desenha.
    // Observa o percurso do serviço: cada ponto novo redesenha o ecrã.
    val percurso by RepositorioCorrida.percurso.collectAsState()
    // Se o serviço está a gravar (muda o texto do botão e liga o cronómetro).
    val aGravar by RepositorioCorrida.aGravar.collectAsState()
    // Posição atual: o último ponto gravado; sem pontos (antes de Iniciar), a posição inicial.
    // "?:" (Elvis): se o da esquerda for null, usa o da direita.
    val posicaoAtual = percurso.lastOrNull() ?: posicaoInicial

    // Distância em metros, calculada pelo repositório.
    val distancia by RepositorioCorrida.distancia.collectAsState()

    // "Agora" do cronómetro: atualizado de 1 em 1 s enquanto se grava.
    var agora by remember { mutableStateOf(SystemClock.elapsedRealtime()) }
    LaunchedEffect(aGravar) {
        // Quando o aGravar muda, este ciclo é cancelado e o efeito recomeça.
        while (aGravar) {
            agora = SystemClock.elapsedRealtime()
            delay(1000) // suspende 1 s sem bloquear o ecrã
        }
    }


    // Tempo da corrida. Antes da 1.ª corrida o inicio é 0, por isso mostra 0.
    // Depois de Parar, o agora deixa de mudar e o tempo fica parado no valor final.
    val tempo = if (RepositorioCorrida.inicio == 0L) 0L else agora - RepositorioCorrida.inicio

    // Estado da câmara: para onde o mapa está a "olhar".
    // O bloco { } corre só da primeira vez e define a posição inicial:
    // centrada em Palmela, com zoom 15 (nível de ruas de uma cidade).
    // O remember guarda este estado entre redesenhos do ecrã; sem ele, a câmara
    // voltava a Palmela sempre que o ecrã se redesenhasse.
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(palmela, 15f)
    }

    // Centra a câmara no utilizador só uma vez, quando chega a 1.ª posição.
    // A chave é "posicaoAtual != null": só muda de false para true uma vez, por isso as
    // posições seguintes não puxam a câmara. Para voltar ao ponto azul: botão do mapa.
    // Está num LaunchedEffect porque o animate é uma função suspend: precisa de uma corrotina.
    LaunchedEffect(posicaoAtual != null) {
        // Smart cast: posicaoAtual é uma val local (não muda), por isso depois do if
        // o Kotlin já a trata como LatLng e não como LatLng?.
        if (posicaoAtual != null) {
            // newLatLngZoom: para onde ir e com que zoom (17 = nível da rua).
            cameraPositionState.animate(CameraUpdateFactory.newLatLngZoom(posicaoAtual, 17f))
        }
    }

    fun iniciarServico(){
        ContextCompat.startForegroundService(context, intent)
    }

    // Lançador da janela "Ativar localização" (aparece por cima da app, sem ir às definições).
    // Callback: se o utilizador carregou em "Ativar", arranca a corrida.
    val lancadorLocalizacao = rememberLauncherForActivityResult(
        ActivityResultContracts.StartIntentSenderForResult()
    ) {resultado ->
        if (resultado.resultCode == Activity.RESULT_OK){
            iniciarServico()
        }
    }

    // Estado do marcador: onde ele está no mapa.
    val palmelaMarkerState = rememberUpdatedMarkerState(position = palmela)

    // MapProperties é uma classe da biblioteca do Google Maps Compose.
    // Permite configurar propriedades visuais e funcionamento do mapa.
    // O GoogleMap recebe o objeto MapProperties através do parâmetro chamado properties.
    // isMyLocationEnabled mostra o ponto azul na posição do utilizador.
    // Recebe o temPermissao e não true: sem permissão, o mapa lança uma SecurityException
    // e a app vai abaixo. Como o temPermissao é um estado, quando o utilizador dá a
    // permissão o ecrã é recomposto e o ponto azul aparece logo.
    val mapProperties = MapProperties(
        mapType = MapType.NORMAL,
        isMyLocationEnabled = temPermissao
    )

    // Chamamos o GoogleMap da biblioteca Maps Compose (não o criamos).
    // Box: empilha o mapa e o botão (o botão fica por cima).
    Box(modifier = modifier.fillMaxSize()) {
        GoogleMap(
            modifier = Modifier.fillMaxSize(),          // agora ocupa a Box toda
            cameraPositionState = cameraPositionState,
            properties = mapProperties
        ) {
            Marker(
                state = palmelaMarkerState,
                title = "Palmela",               // aparece ao tocar no marcador
                snippet = "Marcador em Palmela"  // texto mais pequeno por baixo do título
            )
            // Linha do percurso: laranja e grossa, para se ver bem no mapa escuro.
            Polyline(
                points = percurso,
                color = Color(0xFFFF6D00),
                width = 12f
            )
        }

        // Painel com os dados da corrida, no topo e por cima do mapa.
        Card(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 16.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(24.dp) // espaço entre colunas
            ) {
                Dado(rotulo = "Tempo", valor = formatarTempo(tempo))
                Dado(rotulo = "Distância", valor = "%.2f km".format(distancia / 1000))
                Dado(rotulo = "Ritmo", valor = formatarRitmo(tempo, distancia))
            }
        }

        Button(
            onClick = {
                if (aGravar) {
                    context.stopService(intent) // Parar
                } else {
                    // Iniciar: primeiro verifica se a localização do telemóvel está ligada.
                    val pedido = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 2000L).build()
                    val definicoes = LocationSettingsRequest.Builder()
                        .addLocationRequest(pedido)
                        .build()

                    LocationServices.getSettingsClient(context)
                        .checkLocationSettings(definicoes)
                        .addOnSuccessListener {
                            // Já está ligada: arranca logo.
                            iniciarServico()
                        }
                        .addOnFailureListener { erro ->
                            // Desligada: se der para resolver, mostra a janela "Ativar localização".
                            if (erro is ResolvableApiException) {
                                lancadorLocalizacao.launch(
                                    IntentSenderRequest.Builder(erro.resolution).build()
                                )
                            }
                        }
                }
            },
            enabled = temPermissao, // sem localização não se pode gravar
            modifier = Modifier
                .align(Alignment.BottomCenter) // em baixo, ao centro
                .padding(bottom = 32.dp)
        ) {
            Text(if (aGravar) "Parar" else "Iniciar")
        }
    }



}

@Composable
fun Dado(rotulo: String, valor: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = valor, style = MaterialTheme.typography.titleLarge)
        Text(text = rotulo, style = MaterialTheme.typography.labelMedium)
    }
}

