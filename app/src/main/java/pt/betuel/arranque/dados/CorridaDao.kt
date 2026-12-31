package pt.betuel.arranque.dados

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import androidx.room3.Upsert
import kotlinx.coroutines.flow.Flow

// DAO (Data Access Object): o que se pode fazer com a tabela das corridas.
// É uma interface: só se diz o quê; o código que o faz é gerado pelo KSP.
@Dao
interface CorridaDao {

    // Upsert = update + insert: se já existe uma corrida com este inicio, atualiza-a; senão, cria-a.
    @Upsert
    suspend fun guardar(corrida: Corrida)
    // Todas as corridas, da mais recente para a mais antiga.
    @Query("SELECT * FROM corridas ORDER BY inicio DESC")
    fun todas(): Flow<List<Corrida>>
}