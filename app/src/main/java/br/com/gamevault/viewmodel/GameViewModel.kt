package br.com.gamevault.viewmodel

import android.app.Application
import androidx.lifecycle.*
import br.com.gamevault.data.base.AppDatabase
import br.com.gamevault.data.repository.GameRepository
import br.com.gamevault.model.Game
import kotlinx.coroutines.launch

class GameViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository: GameRepository

    val allGames: LiveData<List<Game>>

    init {

        val dao = AppDatabase
            .getDatabase(application)
            .gameDao()

        repository = GameRepository(dao)

        allGames = repository.allGames
    }

    fun insert(game: Game) =
        viewModelScope.launch {

            repository.insert(game)
        }

    fun delete(game: Game) =
        viewModelScope.launch {

            repository.delete(game)
        }
}
