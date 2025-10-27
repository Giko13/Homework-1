package com.summery3.logic
import com.summery3.models.GameState
import com.summery3.models.Player
class TicTacToeGame(private val boardSize: Int) {
    private val board: Array<Array<Player?>> = Array(boardSize) { arrayOfNulls<Player>(boardSize) }
    var currentPlayer: Player = Player.PLAYER_X
    var gameState: GameState = GameState.RUNNING
    private val totalCells = boardSize * boardSize
    private var moveCount = 0
    fun makeMove(row: Int, col: Int): Boolean {
        if (gameState != GameState.RUNNING || board[row][col] != null) {
            return false
        }
        board[row][col] = currentPlayer
        moveCount++

        if (checkForWin(row, col)) {
            gameState = if (currentPlayer == Player.PLAYER_X) GameState.WIN_X else GameState.WIN_O
        } else if (moveCount == totalCells) {
            gameState = GameState.DRAW
        } else {
            currentPlayer = currentPlayer.getNextPlayer()
        }
        return true
    }
    private fun checkForWin(row: Int, col: Int): Boolean {
        val symbol = board[row][col] ?: return false
        if (board[row].all { it == symbol }) return true
        if ((0 until boardSize).all { board[it][col] == symbol }) return true
        if (row == col) {
            if ((0 until boardSize).all { board[it][it] == symbol }) return true
        }
        if (row + col == boardSize - 1) {
            if ((0 until boardSize).all { board[it][boardSize - 1 - it] == symbol }) return true
        }
        return false
    }
    fun getSymbol(row: Int, col: Int): Player? = board[row][col]
}