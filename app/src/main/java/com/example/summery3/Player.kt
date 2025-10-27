package com.summery3.models
enum class Player(val symbol: String) {
    PLAYER_X("X"),
    PLAYER_O("O");
    fun getNextPlayer(): Player = if (this == PLAYER_X) PLAYER_O else PLAYER_X
}