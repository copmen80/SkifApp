package com.skif.app.ui.navigation

sealed class AppScreens(val route: String) {
    object Home : AppScreens("home")
    object Details : AppScreens("details/{id}") {
        fun passId(id: String): String {
            return "details/$id"
        }
    }
}
