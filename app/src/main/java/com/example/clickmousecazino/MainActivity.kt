package com.example.clickmousecazino


import android.content.Context
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.clickmousecazino.data.db.AppDatabase
import com.example.clickmousecazino.data.entity.ClickEntity
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.clickmousecazino.viewmodel.MainViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.clickmousecazino.ui.auth.AuthScreen
import com.example.clickmousecazino.ui.menu.MainMenuScreen
import com.example.clickmousecazino.ui.profiles.ProfilePickerScreen
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.remember
import androidx.navigation.NavHost
import androidx.navigation.navArgs
import androidx.navigation.navArgument
import androidx.room.Room
import androidx.navigation.compose.composable;
import androidx.navigation.compose.rememberNavController;
import androidx.navigation.NavType;
import androidx.navigation.navArgument



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val nav = rememberNavController()

            val vm: MainViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return MainViewModel(this@MainActivity) as T
                    }
                }
            )

            NavHost(
                navController = nav,
                startDestination = "main_menu"
            ) {

                composable("main_menu") {
                    MainMenuScreen(nav = nav, vm = vm)
                }

                composable(
                    route = "auth/{mode}",
                    arguments = listOf(
                        navArgument("mode") { type = NavType.StringType }
                    )
                ) { backStackEntry ->
                    val mode = backStackEntry.arguments?.getString("mode") ?: "login"
                    AuthScreen(nav = nav, vm = vm, mode = mode)
                }

                composable("profile_picker") {
                    ProfilePickerScreen(nav = nav, vm = vm)
                }

                composable("game") {
                    ClickerScreen(LocalContext.current)
                }
            }
        }
    }
}

@Composable
fun ClickerScreen(context: Context) {


    val scope = rememberCoroutineScope()

    var clicks by remember { mutableStateOf(0) }
    var level by remember { mutableStateOf(1) }
    var showLevelUp by remember { mutableStateOf(false) }

    val progressAnim = remember { Animatable(0f) }

    LaunchedEffect(Unit)
    {

    }

    fun save()
    {

    }

    val (current, need) = progressForLevel(clicks)
    val targetProgress =
        if (need == 0) 1f else current.toFloat() / need

    LaunchedEffect(targetProgress) {
        progressAnim.animateTo(
            targetProgress,
            animationSpec = tween(400)
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0E0E11)),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {

            // 🔝 УРОВЕНЬ
            Text(
                text = "УРОВЕНЬ $level",
                fontSize = 28.sp,
                color = Color.White
            )

            Spacer(Modifier.height(12.dp))

            // 📊 ПРОГРЕСС
            LinearProgressIndicator(
                progress = progressAnim.value,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp),
                color = Color(0xFF6C63FF),
                trackColor = Color.DarkGray
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "До следующего уровня: ${need - current} кликов",
                color = Color.LightGray,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(32.dp))

            // 🖱 МЫШЬ
            Image(
                painter = painterResource(mouseForLevel(level)),
                contentDescription = null,
                modifier = Modifier
                    .size(240.dp)
                    .clickable {
                        clicks++
                        val newLevel = calculateLevel(clicks)

                        if (newLevel > level) {
                            level = newLevel
                            showLevelUp = true
                        } else {
                            level = newLevel
                        }

                        save()
                    }
            )

            Spacer(Modifier.height(32.dp))

            // 🔢 БОЛЬШОЙ СЧЁТЧИК
            Text(
                text = "$clicks",
                fontSize = 48.sp,
                color = Color.White
            )

            Text(
                text = "всего кликов",
                fontSize = 14.sp,
                color = Color.Gray
            )
        }

        // ✨ ЭФФЕКТ LEVEL UP
        AnimatedVisibility(
            visible = showLevelUp,
            enter = scaleIn() + fadeIn(),
            exit = fadeOut()
        ) {
            Text(
                text = "LEVEL UP!",
                fontSize = 48.sp,
                color = Color(0xFF6C63FF)
            )
        }

        LaunchedEffect(showLevelUp) {
            if (showLevelUp) {
                delay(900)
                showLevelUp = false
            }
        }
    }
}

val levelSteps = listOf(0, 500, 1000, 2500, 5000, 7500, 10000)

fun calculateLevel(clicks: Int): Int {
    return levelSteps.indexOfLast { clicks >= it } + 1
}

fun progressForLevel(clicks: Int): Pair<Int, Int> {
    val level = calculateLevel(clicks)
    val currentBase = levelSteps[level - 1]
    val nextBase = levelSteps.getOrElse(level) { currentBase }
    return Pair(clicks - currentBase, nextBase - currentBase)
}

fun mouseForLevel(level: Int): Int {
    return when (level) {
        1 -> R.drawable.mouse_1
        2 -> R.drawable.mouse_2
        3 -> R.drawable.mouse_3
        4 -> R.drawable.mouse_4
        5 -> R.drawable.mouse_5
        6 -> R.drawable.mouse_6
        else -> R.drawable.mouse_7
    }
}

