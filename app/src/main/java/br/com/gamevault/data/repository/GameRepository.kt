package br.com.gamevault.data.repository

import androidx.lifecycle.LiveData
import br.com.gamevault.data.dao.GameDao
import br.com.gamevault.model.Game

class GameRepository(
    private val gameDao: GameDao
) {

    val allGames: LiveData<List<Game>> =
        gameDao.getAllGames()

    suspend fun insert(game: Game) {
        gameDao.insert(game)
    }

    suspend fun delete(game: Game) {
        gameDao.delete(game)
    }
}
