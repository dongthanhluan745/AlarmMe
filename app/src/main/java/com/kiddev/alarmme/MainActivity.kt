package com.kiddev.alarmme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.kiddev.alarmme.ui.home.HomeScreen
import com.kiddev.alarmme.ui.navigation.AppScreen
import com.kiddev.alarmme.ui.screen.onboarding.OnBoardingScreen
import com.kiddev.alarmme.ui.screen.premium.PremiumScreen
import com.kiddev.alarmme.ui.screen.setting.SettingScreen
import com.kiddev.alarmme.ui.screen.splash.SplashScreen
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
    var currentScreen by rememberSaveable { mutableStateOf(AppScreen.SPLASH) }

    when (currentScreen) {
        AppScreen.SPLASH -> {
            SplashScreen(
                onFinished = {
                    currentScreen = AppScreen.ONBOARDING
                },
            )
        }

        AppScreen.ONBOARDING -> {
            OnBoardingScreen(
                onFinish = {
                    currentScreen = AppScreen.HOME
                },
            )
        }

        AppScreen.HOME -> {
            HomeScreen(
                onSettingClick = {
                    currentScreen = AppScreen.SETTINGS
                },
                onPremiumClick = {
                    currentScreen = AppScreen.PREMIUM
                }
            )
        }

        AppScreen.SETTINGS -> {
            SettingScreen(
                onBackClick = {
                    currentScreen = AppScreen.HOME
                }
            )
        }

        else -> {
            PremiumScreen(onBackClick = {
                currentScreen = AppScreen.HOME
            })
        }
    }
}
