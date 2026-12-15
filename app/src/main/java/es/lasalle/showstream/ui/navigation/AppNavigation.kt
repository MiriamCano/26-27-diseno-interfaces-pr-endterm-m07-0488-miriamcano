package es.lasalle.showstream.ui.navigation

import androidx.compose.ui.platform.LocalContext
import es.lasalle.showstream.data.local.SessionManager
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import es.lasalle.showstream.ui.screens.LoginScreen
import es.lasalle.showstream.ui.screens.SplashScreen

/**
 * Gestiona la navegación entre las pantallas de ShowStream
 * Inicialmente muestra Splash y, después de dos segundos, navega automáticamente a Login
 */
@Composable
fun AppNavigation() {

    // Crea y recuerda el controlador de navegación.
    val navController = rememberNavController()
    val context = LocalContext.current
    val sessionManager = SessionManager(context)
    val isLoggedIn = sessionManager.isLoggedIn()

    // Define las pantallas y la navegación de la aplicación.
    NavHost(
        navController = navController,
        startDestination = if (isLoggedIn) "login" else "splash"
    ) {

        // Pantalla inicial.
        composable("splash") {
            SplashScreen(
                onTimeout = {
                    navController.navigate("login") {
                        popUpTo("splash") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        // Pantalla de inicio de sesión.
        composable("login") {
            LoginScreen()
        }
    }
}


