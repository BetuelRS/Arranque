package pt.betuel.arranque.dados

import androidx.room3.Entity
import androidx.room3.PrimaryKey

// Uma corrida guardada no telemóvel. Cada objeto Corrida é uma linha da tabela "corridas",
// e cada propriedade é uma coluna.
@Entity(tableName = "corridas")
data class Corrida(

    // Data e hora do início, em milissegundos desde 1970 (System.currentTimeMillis()).
    // É também a chave: não há duas corridas a começar no mesmo milissegundo.
    @PrimaryKey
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