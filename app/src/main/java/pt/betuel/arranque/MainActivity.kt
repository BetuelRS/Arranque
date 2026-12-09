package pt.betuel.arranque


import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat.checkSelfPermission
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.Marker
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
        // Pedir a permissão é um efeito secundário (abre uma janela do sistema).
        // Fica num LaunchedEffect para não ser repetido a cada recomposição;
        // com a chave Unit, que nunca muda, corre só uma vez, quando o ecrã aparece.
        if (!temPermissao) {
            lancador.launch(arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    // Guarda a posição atual do utilizador.
    // É do tipo LatLng? porque inicialmente ainda não conhecemos a localização,
    // por isso começa com null.
    var posicaoAtual by remember {
        mutableStateOf<LatLng?>(null)
    }

    // Este LaunchedEffect depende de temPermissao.
    // Sempre que o valor da permissão mudar, o bloco volta a executar.
    LaunchedEffect(temPermissao) {
        // Só tentamos obter a localização se o utilizador tiver dado permissão.
        if (temPermissao) {
            // Obtém o cliente responsável pelos serviços de localização do dispositivo.
            val cliente = LocationServices.getFusedLocationProviderClient(context)

            // Solicita a localização atual com elevada precisão.
            // O segundo parâmetro é null porque não precisamos de um token de cancelamento.
            cliente.getCurrentLocation(
                Priority.PRIORITY_HIGH_ACCURACY,
                null
            ).addOnSuccessListener { location ->
                // Verifica se foi possível obter uma localização válida.
                if (location != null) {
                    // Converte a localização recebida (Location) para LatLng,
                    // utilizando a latitude e a longitude.
                    // Guarda o resultado no estado posicaoAtual.
                    posicaoAtual = LatLng(
                        location.latitude,
                        location.longitude
                    )
                }
            }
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

    // Centra a câmara na posição do utilizador.
    // A chave é o posicaoAtual: o bloco corre quando o ecrã aparece (ainda null, não faz nada)
    // e volta a correr quando a posição chega do Fused Location Provider.
    // Está num LaunchedEffect porque o animate é uma função suspend: precisa de uma corrotina.
    LaunchedEffect(posicaoAtual) {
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
    }
}

