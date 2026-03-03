package com.example.clickmousecazino.viewmodel

import android.content.Context
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clickmousecazino.data.db.AppDatabase
import com.example.clickmousecazino.data.entity.UserEntity
import com.example.clickmousecazino.data.repository.UserRepository
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class MainViewModel(context: Context) : ViewModel() {

    private val repo = UserRepository(
        AppDatabase.get(context).userDao()
    )

    var users by mutableStateOf<List<UserEntity>>(emptyList())
        private set

    var activeUser by mutableStateOf<UserEntity?>(null)

    fun loadUsers() = viewModelScope.launch {
        users = repo.getUsers()
    }

    fun login(username: String, password: String, onSuccess: () -> Unit) =
        viewModelScope.launch {
            val user = repo.login(username, password)
            if (user != null) {
                activeUser = user
                onSuccess()
            }
        }

    fun register(username: String, password: String, onSuccess: () -> Unit) =
        viewModelScope.launch {
            repo.register(UserEntity(username = username, password = password))
            loadUsers()
            onSuccess()
        }
}