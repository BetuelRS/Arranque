package pt.betuel.arranque.dados

import androidx.room3.Database
import androidx.room3.RoomDatabase

// A base de dados da app: que tabelas tem (entities) e que DAOs dá.
// É abstrata porque o código que falta é gerado pelo KSP (BaseDados_Impl).
// version: sobe sempre que uma tabela mudar, para a Room saber que tem de a atualizar.
@Database(entities = [Corrida::class], version = 1, exportSchema = false)
abstract class BaseDados : RoomDatabase() {
    abstract fun corridaDao(): CorridaDao
}