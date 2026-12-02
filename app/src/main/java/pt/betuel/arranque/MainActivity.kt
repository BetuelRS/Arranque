package pt.betuel.arranque

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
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
    // Estado da câmara: para onde o mapa está a "olhar".
    // O bloco { } corre só da primeira vez e define a posição inicial:
    // centrada em Palmela, com zoom 15 (nível de ruas de uma cidade).
    // O remember guarda este estado entre redesenhos do ecrã; sem ele, a câmara
    // voltava a Palmela sempre que o ecrã se redesenhasse.
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(palmela, 15f)
    }

    // Estado do marcador: onde ele está no mapa.
    val palmelaMarkerState = rememberUpdatedMarkerState(position = palmela)

    // Chamamos o GoogleMap da biblioteca Maps Compose (não o criamos).
    GoogleMap(
        modifier = modifier.fillMaxSize(),          // ocupa o espaço todo que lhe dão
        cameraPositionState = cameraPositionState   // usa a câmara que definimos acima
    ) {
        // Tudo o que fica dentro destas chavetas é desenhado em cima do mapa.
        Marker(
            state = palmelaMarkerState,
            title = "Palmela",               // aparece ao tocar no marcador
            snippet = "Marcador em Palmela"  // texto mais pequeno por baixo do título
        )
    }
}
