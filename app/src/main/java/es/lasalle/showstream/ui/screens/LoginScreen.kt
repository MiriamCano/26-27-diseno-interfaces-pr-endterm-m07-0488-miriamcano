package es.lasalle.showstream.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.lasalle.showstream.ui.theme.ShowStreamTheme

/**
 * Pantalla de inicio de sesión de ShowStream.
 *
 * Permite al usuario introducir sus credenciales
 * para acceder al catálogo de series.
 */
@Composable
fun LoginScreen() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "ShowStream",
            style = MaterialTheme.typography.headlineLarge
        )
    }
}
/**
 * Vista previa de la pantalla de inicio de sesión.
 *
 * Permite visualizar el diseño desde Android Studio
 * sin ejecutar la aplicación en un dispositivo.
 */
@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    ShowStreamTheme {
        LoginScreen()
    }
}

