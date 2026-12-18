package es.lasalle.showstream.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import es.lasalle.showstream.data.local.SessionManager
import es.lasalle.showstream.ui.screens.LoginScreen
import es.lasalle.showstream.ui.screens.ShowListScreen
import es.lasalle.showstream.ui.screens.SplashScreen
import es.lasalle.showstream.ui.screens.ShowDetailScreen

/**
 * Gestiona la navegación entre las pantallas de ShowStream.
 */
@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val context = LocalContext.current
    val sessionManager = SessionManager(context)

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        // Pantalla inicial.
        composable("splash") {
            SplashScreen(
                onTimeout = {
                    val destination = if (sessionManager.isLoggedIn()) {
                        "catalog"
                    } else {
                        "login"
                    }

                    navController.navigate(destination) {
                        popUpTo("splash") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        // Pantalla de inicio de sesión.
        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("catalog") {
                        popUpTo("login") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        // Pantalla principal del catálogo.
        composable(route = "catalog") {
            ShowListScreen(
                onLogout = {
                    sessionManager.clearSession()
                    navController.navigate("login") {
                        popUpTo("catalog") {
                            inclusive = true
                        }
                    }
                },
                onShowClick = { showId ->
                    navController.navigate("detail/$showId")
                }
            )
        }
        // Pantalla de detalle de una serie.
        composable(route = "detail/{showId}") { backStackEntry ->

            val showId = backStackEntry.arguments
                ?.getString("showId")
                ?.toIntOrNull()

            if (showId != null) {
                ShowDetailScreen(
                    showId = showId,
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}
