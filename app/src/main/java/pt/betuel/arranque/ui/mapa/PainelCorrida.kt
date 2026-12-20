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
import pt.betuel.arranque.corrida.EstadoGps
import pt.betuel.arranque.ui.formatarRitmo
import pt.betuel.arranque.ui.formatarTempo

// Painel com os dados da corrida: tempo, distância e ritmo, lado a lado,
// e por baixo um aviso quando o sinal GPS não está bom.
// Só mostra o que recebe; quem calcula os valores é o EcraMapa.
@Composable
fun PainelCorrida(
    tempo: Long,
    distancia: Float,
    estadoGps: EstadoGps?,
    modifier: Modifier = Modifier
) {
    // Texto do aviso. "when (estadoGps)" compara o valor com cada caso.
    // Sem else: o Kotlin sabe todos os valores possíveis do enum (e o null),
    // por isso obriga a tratá-los todos. Se um dia se juntar um valor novo ao
    // EstadoGps, isto deixa de compilar até se decidir o que mostrar.
    val aviso = when (estadoGps) {
        EstadoGps.A_PROCURAR -> "À procura de sinal GPS…"
        EstadoGps.PERDIDO -> "Sinal GPS perdido"
        EstadoGps.BOM, null -> null // nada a avisar
    }

    Card(modifier = modifier) {
        // Column: os dados numa linha e o aviso por baixo, centrados.
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) { // espaço entre colunas
                Dado(rotulo = "Tempo", valor = formatarTempo(tempo))
                Dado(rotulo = "Distância", valor = "%.2f km".format(distancia / 1000))
                Dado(rotulo = "Ritmo", valor = formatarRitmo(tempo, distancia))
            }
            // Só desenha o aviso se houver um.
            if (aviso != null) {
                Text(
                    text = aviso,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error // cor de erro do tema
                )
            }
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
