package com.kiddev.alarmme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.kiddev.alarmme.ui.navigation.AppNavGraph
import com.kiddev.alarmme.ui.theme.AlarmMeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AlarmMeTheme {
                AlarmMeApp()
            }
        }
    }
}
@Composable
fun AlarmMeApp() {
    val navController = rememberNavController()
    AppNavGraph(
        navController = navController
    )
}
