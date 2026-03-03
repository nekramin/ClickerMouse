package com.example.clickmousecazino.data.repository

import com.example.clickmousecazino.data.dao.UserDao
import com.example.clickmousecazino.data.entity.UserEntity

class UserRepository(private val dao: UserDao) {

    suspend fun register(user: UserEntity) =
        dao.insert(user)

    suspend fun login(username: String, password: String) =
        dao.login(username, password)

    suspend fun getUsers() =
        dao.getAllUsers()

    suspend fun getUser(id: Int) =
        dao.getUser(id)

    suspend fun update(user: UserEntity) =
        dao.update(user)
}