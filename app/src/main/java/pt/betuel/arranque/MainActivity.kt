package pt.betuel.arranque


import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.Looper
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.checkSelfPermission
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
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
import pt.betuel.arranque.ui.theme.ArranqueTheme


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

    LaunchedEffect(temPermissao) {
        if (temPermissao) {
            ContextCompat.startForegroundService(
                context, Intent(context, ServicoCorrida::class.java)
            )
        }
    }



    // Guarda a posição atual do utilizador.
    // É do tipo LatLng? porque inicialmente ainda não conhecemos a localização,
    // por isso começa com null.
    var posicaoAtual by remember {
        mutableStateOf<LatLng?>(null)
    }

    // Pontos da corrida, por ordem; é o que a Polyline desenha.
    var percurso by remember {
        mutableStateOf<List<LatLng>>(emptyList())
    }

    // Recebe a posição de 2 em 2 s enquanto o ecrã existir.
    // DisposableEffect porque é preciso parar o GPS à saída (onDispose).
    DisposableEffect(temPermissao) {
        if (temPermissao) {
            val cliente = LocationServices.getFusedLocationProviderClient(context)

            val pedido = LocationRequest.Builder(
                Priority.PRIORITY_HIGH_ACCURACY,
                2000L
            ).build()

            // Chamado pelo Android a cada atualização; pode trazer vários pontos.
            val callback = object : LocationCallback() {
                override fun onLocationResult(result: LocationResult) {
                    for (location in result.locations) {
                        val ponto = LatLng(
                            location.latitude,
                            location.longitude
                        )
                        // Lista nova (e não alterada) para o Compose redesenhar.
                        percurso = percurso + ponto
                        posicaoAtual = ponto
                    }
                }
            }

            cliente.requestLocationUpdates(
                pedido,
                callback,
                Looper.getMainLooper()
            )
            // Sem isto o GPS continuava ligado depois de sair do ecrã.
            onDispose {
                cliente.removeLocationUpdates(callback)
            }
        } else {
            onDispose { } // sem permissão não há nada para parar
        }
    }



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
        // Cópia local: o posicaoAtual é um estado (propriedade delegada com "by") e pode mudar
        // entre o if e o animate, por isso o Kotlin não garante que deixou de ser null.
        // Numa val local o valor não muda, e depois do if o Kotlin já a trata como LatLng.
        val posicao = posicaoAtual
        if (posicao != null) {
            // newLatLngZoom: para onde ir e com que zoom (17 = nível da rua).
            cameraPositionState.animate(CameraUpdateFactory.newLatLngZoom(posicao, 17f))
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
    GoogleMap(
        modifier = modifier.fillMaxSize(),          // ocupa o espaço todo que lhe dão
        cameraPositionState = cameraPositionState,  // usa a câmara que definimos acima
        properties = mapProperties                  // tipo de mapa e ponto azul
    ) {
        // Tudo o que fica dentro destas chavetas é desenhado em cima do mapa.
        Marker(
            state = palmelaMarkerState,
            title = "Palmela",               // aparece ao tocar no marcador
            snippet = "Marcador em Palmela"  // texto mais pequeno por baixo do título
        )
        Polyline(points = percurso) // linha do percurso
    }
}

