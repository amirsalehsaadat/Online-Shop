package com.Amir.onlineshop.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.Amir.onlineshop.ui.Screen.authScreens.authScreen
import com.Amir.onlineshop.ui.Screen.authScreens.loginScreen
import com.Amir.onlineshop.ui.Screen.mainScreen
import com.Amir.onlineshop.ui.Screen.authScreens.registerScreen
import com.Amir.onlineshop.ui.Screen.authScreens.splashScreen
import com.Amir.onlineshop.ui.Screen.profileScreen.profileEdit
import com.Amir.onlineshop.ui.Screen.profileScreen.profileMain

@Composable
fun setupNavigation() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = Screens.Splash.route)
    {
        composable(route = Screens.Splash.route) {
            splashScreen(navController)
        }

        composable(route = Screens.Auth.route) {
            authScreen(navController)
        }

        composable(route = Screens.Register.route) {
            registerScreen(navController = navController)
        }

        composable(route = Screens.Login.route) {
            loginScreen(navController = navController)
        }

        composable(route = Screens.Main.route) {
            mainScreen(navController = navController)
        }

        composable(route = Screens.ProfileMain.route) {
            profileMain(navController = navController)
        }

        composable(route = Screens.ProfileEdit.route) {
            profileEdit(navController = navController)
        }
    }
}