package com.summery3.viewmodels
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.summery3.logic.TicTacToeGame
import com.summery3.models.GameState
import com.summery3.models.Player
class GameViewModel(boardSize: Int) : ViewModel() {

    private val gameEngine = TicTacToeGame(boardSize)
    private val _boardState = MutableLiveData<Triple<Int, Int, Player?>>()
    val boardState: LiveData<Triple<Int, Int, Player?>> = _boardState
    private val _gameState = MutableLiveData<GameState>()
    val gameState: LiveData<GameState> = _gameState
    private val _currentPlayer = MutableLiveData<Player>()
    val currentPlayer: LiveData<Player> = _currentPlayer
    init {
        _gameState.value = GameState.RUNNING
        _currentPlayer.value = gameEngine.currentPlayer
    }
    fun handleCellClick(row: Int, col: Int) {
        if (gameEngine.makeMove(row, col)) {
            _boardState.value = Triple(row, col, gameEngine.getSymbol(row, col))
            _gameState.value = gameEngine.gameState
            _currentPlayer.value = gameEngine.currentPlayer
        }
    }
}