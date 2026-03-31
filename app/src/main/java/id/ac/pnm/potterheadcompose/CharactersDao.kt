package id.ac.pnm.potterheadcompose

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import id.ac.pnm.potterheadcompose.model.Character

@Dao
interface CharactersDao {

    @Query("SELECT * FROM characters")
    suspend fun getCharacters() : List<Character>

    @Insert
    suspend fun insert(vararg character: Character)

}