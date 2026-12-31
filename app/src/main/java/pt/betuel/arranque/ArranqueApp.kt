package pt.betuel.arranque


import android.app.Application
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import pt.betuel.arranque.dados.BaseDados

// A app inteira: o Android cria-a antes de qualquer ecrã ou serviço, e só há uma.
// Por isso é o sítio certo para a base de dados, que também deve ser só uma.
class ArranqueApp : Application() {

    // "by lazy": só é criada da primeira vez que alguém a usar, e depois é sempre a mesma.
    val baseDados: BaseDados by lazy {
        Room.databaseBuilder<BaseDados>(this, "arranque.db") // nome do ficheiro no telemóvel
            .setDriver(AndroidSQLiteDriver())                // usa o SQLite que vem com o Android
            .build()
    }

    val escopo = CoroutineScope(SupervisorJob() + Dispatchers.Main)
}