package id.ac.pnm.potterheadcompose

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import id.ac.pnm.potterheadcompose.model.Character

@Database(entities = [Character::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun characterDao() : CharactersDao

    companion object {
        @Volatile
        var INSTANCE: AppDatabase? = null

        fun getDatabase(applicationContext : Context) : AppDatabase{
            return INSTANCE ?: Room.databaseBuilder(
                applicationContext,
                AppDatabase::class.java, "database-name"
            ).build()
                .also { INSTANCE = it }

        }
    }
}