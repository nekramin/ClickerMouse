package com.example.clickmousecazino.ui.auth

import android.widget.Button
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.clickmousecazino.viewmodel.MainViewModel
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

@Composable
fun AuthScreen(nav: NavController, vm: MainViewModel, mode: String) {

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var repeat by remember { mutableStateOf("") }

    Column {
        TextField(username, { username = it }, label = { Text("Имя") })
        TextField(password, { password = it }, label = { Text("Пароль") })

        if (mode == "register") {
            TextField(repeat, { repeat = it }, label = { Text("Повтори пароль") })
        }

        Button(onClick = {
            if (password.length < 8) return@Button
            if (mode == "register" && password != repeat) return@Button

            if (mode == "login") {
                vm.login(username, password) {
                    nav.popBackStack()
                }
            } else {
                vm.register(username, password) {
                    nav.popBackStack()
                }
            }
        }) {
            Text(if (mode == "login") "Войти" else "Зарегистрироваться")
        }
    }
}