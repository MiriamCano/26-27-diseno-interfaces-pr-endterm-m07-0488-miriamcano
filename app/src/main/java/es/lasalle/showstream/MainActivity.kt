package es.lasalle.showstream

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import es.lasalle.showstream.ui.navigation.AppNavigation
import es.lasalle.showstream.ui.theme.ShowStreamTheme

/**
 * Actividad principal de ShowStream
 * Es el punto de entrada de la aplicación y muestra la pantalla de inicio de sesión
 */
class MainActivity : ComponentActivity() {

    /**
     * Inicializa la interfaz de usuario de la aplicación
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            ShowStreamTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    Box(
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        AppNavigation()
                    }
                }
            }
        }
    }
}
