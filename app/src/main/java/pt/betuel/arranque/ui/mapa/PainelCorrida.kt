package pt.betuel.arranque.ui.mapa

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import pt.betuel.arranque.ui.formatarRitmo
import pt.betuel.arranque.ui.formatarTempo

// Painel com os dados da corrida: tempo, distância e ritmo, lado a lado.
// Só mostra o que recebe; quem calcula os valores é o EcraMapa.
@Composable
fun PainelCorrida(tempo: Long, distancia: Float, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp) // espaço entre colunas
        ) {
            Dado(rotulo = "Tempo", valor = formatarTempo(tempo))
            Dado(rotulo = "Distância", valor = "%.2f km".format(distancia / 1000))
            Dado(rotulo = "Ritmo", valor = formatarRitmo(tempo, distancia))
        }
    }
}

// Um valor grande com o rótulo pequeno por baixo.
@Composable
private fun Dado(rotulo: String, valor: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = valor, style = MaterialTheme.typography.titleLarge)
        Text(text = rotulo, style = MaterialTheme.typography.labelMedium)
    }
}
