package com.betblocker.betblocker.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.betblocker.betblocker.ui.* // Ini otomatis meng-import semua layar termasuk AboutAppScreen

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = NavRoutes.Login.route
    ) {
        // --- DAFTAR ALAMAT (ROUTE) ---
        composable(NavRoutes.Login.route) { LoginScreen(navController) }
        composable(NavRoutes.Register.route) { RegisterScreen(navController) }

        composable(NavRoutes.Assessment.route) { AssessmentScreen(navController) }
        composable(NavRoutes.Home.route) { HomeScreen(navController) }
        composable(NavRoutes.Chat.route) { ChatScreen(navController) }
        composable(NavRoutes.Panic.route) { PanicScreen(navController) }
        composable(NavRoutes.Report.route) { ReportScreen(navController) }
        composable(NavRoutes.Browse.route) { BrowseScreen(navController) }
        composable(NavRoutes.Profile.route) { ProfileScreen(navController) }
        composable(NavRoutes.AboutRole.route) { AboutRoleScreen(navController) }

        // --- INI YANG TADI KURANG (Fix Force Close) ---
        composable("about_app") { AboutAppScreen(navController) }
    }
}