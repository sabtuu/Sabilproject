package com.sabilpangestu0079.sabilproject.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.sabilpangestu0079.sabilproject.ui.screen.MainScreen
import com.sabilpangestu0079.sabilproject.navigation.AboutScreen
import com.sabilpangestu0079.sabilproject.navigation.ResultScreen
import androidx.navigation.navArgument
import androidx.navigation.NavType

@Composable
fun SetupNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Main.route
    ) {
        composable(route = Screen.Main.route) {
            MainScreen(navController = navController)
        }

        composable(route = Screen.About.route) {
            AboutScreen(navController = navController)
        }

        composable(
            route = Screen.Result.route,
            arguments = listOf(
                navArgument("judul") { type = NavType.StringType },
                navArgument("isi") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val judul = backStackEntry.arguments?.getString("judul") ?: ""
            val isi = backStackEntry.arguments?.getString("isi") ?: ""
            ResultScreen(judul = judul, isi = isi, navController = navController)
        }
    }
}