package com.kiddev.alarmme.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.kiddev.alarmme.ui.home.HomeScreen
import com.kiddev.alarmme.ui.screen.onboarding.OnBoardingScreen
import com.kiddev.alarmme.ui.screen.premium.PremiumScreen
import com.kiddev.alarmme.ui.screen.setting.SettingScreen
import com.kiddev.alarmme.ui.screen.splash.SplashScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
){
    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH,
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(
                onFinished = {
                    navController.navigate(Routes.ONBOARDING){
                        popUpTo(Routes.SPLASH){
                            inclusive = true
                        }
                    }
                },
            )
        }
        composable(Routes.ONBOARDING) {
            OnBoardingScreen(
                onFinish = {
                    navController.navigate(Routes.HOME){
                        popUpTo(Routes.ONBOARDING){
                            inclusive = true
                        }
                    }
                },
            )
        }
        composable(Routes.HOME) {
            HomeScreen(
                onSettingClick = {
                    navController.navigate(Routes.SETTINGS)
                },
                onPremiumClick = {
                    navController.navigate(Routes.PREMIUM)
                },
            )
        }
        composable(Routes.SETTINGS) {
            SettingScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
        composable(Routes.PREMIUM) {
            PremiumScreen(
                onBackClick = { navController.popBackStack() },
            )
        }
    }
}