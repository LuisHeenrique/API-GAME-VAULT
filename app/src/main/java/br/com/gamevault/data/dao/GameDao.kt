package br.com.gamevault.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import br.com.gamevault.model.Game

@Dao
interface GameDao {

    @Insert
    suspend fun insert(game: Game)

    @Delete
    suspend fun delete(game: Game)

    @Query("SELECT * FROM games ORDER BY id DESC")
    fun getAllGames(): LiveData<List<Game>>
}
