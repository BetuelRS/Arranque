package pt.betuel.arranque.dados

import androidx.room3.Entity
import androidx.room3.PrimaryKey

// Uma corrida guardada no telemóvel. Cada objeto Corrida é uma linha da tabela "corridas",
// e cada propriedade é uma coluna.
@Entity(tableName = "corridas")
data class Corrida(
    // Número único de cada corrida. Com 0, é a Room que escolhe o próximo número livre.
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    // Data e hora do início, em milissegundos desde 1970 (System.currentTimeMillis()).
    val inicio: Long,
    // Duração em milissegundos.
    val duracao: Long = 0,
    // Distância em metros.
    val distancia: Float = 0f,
    // Todos os pontos do percurso, codificados num só texto (polyline).
    val percurso: String = "",
    // false enquanto a corrida decorre. Se ficar false, a app morreu a meio.
    val terminada: Boolean = false
)