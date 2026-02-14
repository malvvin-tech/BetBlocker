package com.betblocker.betblocker.navigation

sealed class NavRoutes(val route: String) {
    object Login : NavRoutes("login")
    object Register : NavRoutes("register") // <-- INI BARU
    object Assessment : NavRoutes("assessment")
    object Home : NavRoutes("home")
    object Chat : NavRoutes("chat")
    object Panic : NavRoutes("panic")
    object Report : NavRoutes("report")
    object Browse : NavRoutes("browse")
    object Profile : NavRoutes("profile")
    object AboutRole : NavRoutes("about_role")
}