package com.example.homework10

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class UserViewModel : ViewModel() {
    private val _userList = MutableLiveData<MutableList<User>>(mutableListOf())
    val userList: LiveData<MutableList<User>> get() = _userList
    fun addUser(user: User) {
        val currentList = _userList.value ?: mutableListOf()
        if (currentList.any { it.email == user.email }) {
            return
        }
        currentList.add(user)
        _userList.value = currentList
    }
    fun updateUser(updatedUser: User) {
        val currentList = _userList.value ?: return
        val index = currentList.indexOfFirst { it.email == updatedUser.email }

        if (index != -1) {
            currentList[index] = updatedUser
            _userList.value = currentList
        }
    }
    fun deleteUser(user: User) {
        val currentList = _userList.value ?: return
        val wasRemoved = currentList.removeIf { it.email == user.email }

        if (wasRemoved) {
            _userList.value = currentList
        }
    }
}