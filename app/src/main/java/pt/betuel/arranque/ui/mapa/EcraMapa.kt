package pt.betuel.arranque.ui.mapa

import android.Manifest
import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.location.LocationManager
import android.os.Build
import android.os.SystemClock
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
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
import androidx.core.location.LocationManagerCompat
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationSettingsRequest
import com.google.android.gms.location.Priority
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState
import kotlinx.coroutines.delay
import pt.betuel.arranque.corrida.EstadoGps
import pt.betuel.arranque.corrida.RepositorioCorrida
import pt.betuel.arranque.corrida.ServicoCorrida
import pt.betuel.arranque.corrida.criarPedidoGps
import pt.betuel.arranque.ui.formatarRitmo
import pt.betuel.arranque.ui.formatarTempo

// Coordenadas de Palmela: latitude (norte/sul) e longitude (este/oeste).
// Fica fora das funções porque é só um valor fixo, não precisa de Compose.
private val palmela = LatLng(38.5690, -8.9010)

// Cor da linha do percurso: laranja, para se ver bem no mapa escuro.
private val corPercurso = Color(0xFFFF6D00)

// Ecrã principal: mapa com o percurso, painel com os dados e botão Iniciar/Parar.
@Composable
fun EcraMapa(modifier: Modifier = Modifier) {

    // Contexto da app: o checkSelfPermission precisa dele para saber de que app se trata.
    val context = LocalContext.current
    val intent = Intent(context, ServicoCorrida::class.java)

    // ---------- Permissões ----------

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

    // Estado da localização do telemóvel: true se está ligada (é diferente da permissão:
    // a app pode ter permissão e o utilizador ter a localização desligada).
    // O LocationManager é o serviço do Android que sabe se a localização está ligada.
    // Usa-se o LocationManagerCompat porque o isLocationEnabled do LocationManager só
    // existe a partir da API 28, e a app suporta desde a 26.
    var localizacaoLigada by remember {
        mutableStateOf(
            LocationManagerCompat.isLocationEnabled(
                context.getSystemService(
                    Context.LOCATION_SERVICE
                ) as LocationManager
            )
        )
    }

    // Mantém o localizacaoLigada atualizado enquanto o ecrã existe.
    // DisposableEffect(Unit): o bloco corre uma vez, quando o ecrã aparece, e o onDispose
    // corre quando o ecrã desaparece. Serve para "registar ao entrar, limpar ao sair".
    DisposableEffect(Unit) {
        // a. O receiver: o Android chama o onReceive quando acontece o que ele escuta.
        // "object : BroadcastReceiver()" cria um objeto de uma classe sem nome que herda
        // do BroadcastReceiver; o override diz o que fazer quando chega o aviso.
        val locationReceiver = object : BroadcastReceiver(){
            override fun onReceive(
                context: Context?,
                intent: Intent?
            ){
                // O aviso só diz "a localização mudou", não diz para quê:
                // por isso volta-se a perguntar ao LocationManager se está ligada.
                // Mudar o estado faz o ecrã recompor-se (ponto azul e câmara).
                if (intent?.action == LocationManager.MODE_CHANGED_ACTION){
                    val locationManager = context?.getSystemService(
                        Context.LOCATION_SERVICE
                    ) as LocationManager

                    localizacaoLigada = LocationManagerCompat.isLocationEnabled(
                        locationManager
                    )
                }
            }
        }

        // b. Registar o receiver. O IntentFilter diz o que ele escuta: MODE_CHANGED_ACTION,
        // que o Android envia quando a localização do telemóvel é ligada ou desligada.
        // RECEIVER_NOT_EXPORTED: só o sistema e a própria app lhe podem enviar avisos,
        // outras apps não (é a mesma ideia do exported="false" do serviço).
        val filter = IntentFilter(
            LocationManager.MODE_CHANGED_ACTION
        )
        ContextCompat.registerReceiver(
            context,
            locationReceiver,
            filter,
            ContextCompat.RECEIVER_NOT_EXPORTED
        )
        // c. Tirar o receiver ao sair do ecrã. Sem isto, cada vez que o ecrã fosse criado
        // de novo (por exemplo, ao rodar) ficava mais um receiver vivo: fuga de memória.
        // O DisposableEffect é obrigado a terminar com um onDispose.
        onDispose {
            context.unregisterReceiver(locationReceiver)
        }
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

    // Ao abrir o ecrã, pede de uma vez tudo o que ainda falta.
    LaunchedEffect(Unit) {
        val emFalta = permissoesEmFalta(context, temPermissao)
        // Só abre a janela se faltar alguma coisa.
        if (emFalta.isNotEmpty()) {
            lancador.launch(emFalta.toTypedArray())
        }
    }

    // ---------- Posição e dados da corrida ----------

    // Posição ao abrir a app, só para pôr a câmara no utilizador antes de haver corrida.
    var posicaoInicial by remember {
        mutableStateOf<LatLng?>(null)
    }

    // Pede a posição uma vez quando há permissão e a localização está ligada: ao abrir,
    // logo depois de a permissão ser dada, ou logo depois de a localização ser ligada.
    // A chave é a expressão inteira: o efeito recomeça quando o valor dela muda
    // (de false para true), não sempre que o ecrã se redesenha.
    // O if repete a condição porque o efeito também corre quando a chave passa a false,
    // e aí não vale a pena pedir (com a localização desligada a posição vem null).
    LaunchedEffect(temPermissao && localizacaoLigada) {
        if (temPermissao && localizacaoLigada) {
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
    // Distância em metros, calculada pelo repositório.
    val distancia by RepositorioCorrida.distancia.collectAsState()

    // Posição atual: o último ponto gravado; sem pontos (antes de Iniciar), a posição inicial.
    // "?:" (Elvis): se o da esquerda for null, usa o da direita.
    val posicaoAtual = percurso.lastOrNull() ?: posicaoInicial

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
// Estado do sinal GPS, só durante a corrida (fora dela não há nada a avisar).
    // Usa o "agora" do cronómetro: como ele muda de 1 em 1 s, o estado também é
    // atualizado de 1 em 1 s (é assim que os 10 s sem pontos acabam por ser detetados).
    val estadoGps = if (aGravar) RepositorioCorrida.estadoGps(agora) else null
    // ---------- Câmara ----------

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

    // ---------- Iniciar a corrida ----------

    fun iniciarServico() {
        ContextCompat.startForegroundService(context, intent)
    }

    // Lançador da janela "Ativar localização" (aparece por cima da app, sem ir às definições).
    // Callback: se o utilizador carregou em "Ativar", arranca a corrida.
    val lancadorLocalizacao = rememberLauncherForActivityResult(
        ActivityResultContracts.StartIntentSenderForResult()
    ) { resultado ->
        if (resultado.resultCode == Activity.RESULT_OK) {
            iniciarServico()
        }
    }

    // ---------- Mapa ----------

    // MapProperties é uma classe da biblioteca do Google Maps Compose.
    // Permite configurar propriedades visuais e funcionamento do mapa.
    // O GoogleMap recebe o objeto MapProperties através do parâmetro chamado properties.
    // isMyLocationEnabled mostra o ponto azul na posição do utilizador.
    // Recebe o temPermissao e não true: sem permissão, o mapa lança uma SecurityException
    // e a app vai abaixo. Como o temPermissao é um estado, quando o utilizador dá a
    // permissão o ecrã é recomposto e o ponto azul aparece logo.
    // Também depende do localizacaoLigada: a camada do ponto azul só pede a localização
    // ao sistema quando é ligada. Se arrancou com a localização desligada, ficava "a dormir";
    // assim, quando a localização é ligada, passa de false para true e volta a pedir.
    val mapProperties = MapProperties(
        mapType = MapType.NORMAL,
        isMyLocationEnabled = (temPermissao && localizacaoLigada)
    )

    // ---------- O que se vê ----------

    // Box: empilha o mapa, o painel e o botão (os últimos ficam por cima).
    Box(modifier = modifier.fillMaxSize()) {
        // Chamamos o GoogleMap da biblioteca Maps Compose (não o criamos).
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            properties = mapProperties
        ) {
            // Linha do percurso: grossa, para se ver bem.
            Polyline(
                points = percurso,
                color = corPercurso,
                width = 12f
            )
        }

        // Painel com os dados da corrida, no topo e por cima do mapa.
        PainelCorrida(
            tempo = tempo,
            distancia = distancia,
            estadoGps = estadoGps,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 16.dp)
        )

        Button(
            onClick = {
                if (aGravar) {
                    context.stopService(intent) // Parar
                } else {
                    // Iniciar: primeiro verifica se a localização do telemóvel está ligada.
                    verificarLocalizacao(
                        context = context,
                        quandoLigada = { iniciarServico() },
                        quandoDesligada = { pedido -> lancadorLocalizacao.launch(pedido) }
                    )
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

// Lista das permissões que ainda faltam pedir. Começa vazia.
private fun permissoesEmFalta(context: Context, temPermissao: Boolean): List<String> {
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

    return emFalta
}

// Pergunta ao Android se as definições de localização servem para o pedido da corrida.
// Se servem, chama quandoLigada. Se não, e der para resolver, chama quandoDesligada
// com o pedido da janela "Ativar localização" (quem a mostra é o lançador do ecrã).
private fun verificarLocalizacao(
    context: Context,
    quandoLigada: () -> Unit,
    quandoDesligada: (IntentSenderRequest) -> Unit
) {
    val definicoes = LocationSettingsRequest.Builder()
        .addLocationRequest(criarPedidoGps())
        .build()

    LocationServices.getSettingsClient(context)
        .checkLocationSettings(definicoes)
        .addOnSuccessListener {
            // Já está ligada: arranca logo.
            quandoLigada()
        }
        .addOnFailureListener { erro ->
            // Desligada: se der para resolver, pede para mostrar a janela.
            if (erro is ResolvableApiException) {
                quandoDesligada(IntentSenderRequest.Builder(erro.resolution).build())
            }
        }
}
