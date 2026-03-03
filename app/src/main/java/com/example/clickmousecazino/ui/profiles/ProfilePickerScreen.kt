package com.example.clickmousecazino.ui.profiles
import androidx.compose.runtime.Composable
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.clickmousecazino.viewmodel.MainViewModel


@Composable
fun ProfilePickerScreen(
    nav: NavController,
    vm: MainViewModel
) {
    vm.users.forEach { user ->
        Card(
            modifier = Modifier.clickable {

                nav.popBackStack()
            }
        ) {
            Column {
                Text(user.username)
                Text("Клики: ${user.clicks}")
                Text("Уровень: ${user.level}")
            }
        }
    }
}