package com.app.mobile.ui.navigation

/**
 * Navigation routes for the application
 * Defines all the screens and their routes
 */
sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
    object TaskDetail : Screen("task/{taskId}") {
        fun createRoute(taskId: Long) = "task/$taskId"
    }
    object CreateTask : Screen("create_task")
}
