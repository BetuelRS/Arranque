package pt.betuel.arranque

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import pt.betuel.arranque.ui.mapa.EcraMapa
import pt.betuel.arranque.ui.theme.ArranqueTheme

// Ponto de entrada da app: só monta o tema e mostra o ecrã do mapa.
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
