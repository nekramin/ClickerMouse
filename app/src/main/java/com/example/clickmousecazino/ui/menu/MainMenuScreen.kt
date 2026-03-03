package com.example.clickmousecazino.ui.menu

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavController
import com.example.clickmousecazino.viewmodel.MainViewModel

@Composable
fun MainMenuScreen(nav: NavController, vm: MainViewModel) {
    LaunchedEffect (Unit) { vm.loadUsers() }

    Column {
        Row {
            Button (onClick = { nav.navigate("auth/login") }) {
                Text("Войти")
            }
            Button(onClick = { nav.navigate("auth/register") }) {
                Text("Регистрация")
            }
        }

        Button(
            enabled = vm.activeUser != null,
            onClick = { nav.navigate("game") }
        ) {
            Text("Играть")
        }

        vm.users.forEach {
            Text("${it.username} | lvl ${it.level}")
        }
    }
}