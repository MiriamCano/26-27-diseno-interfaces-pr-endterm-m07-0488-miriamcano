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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.material3.Button

/**
 * Pantalla de inicio de sesión de ShowStream.
 *
 * Permite al usuario introducir sus credenciales
 * para acceder al catálogo de series.
 */
@Composable
fun LoginScreen() {
    /**
     * Estado que almacena el correo electrónico
     * introducido por el usuario.
     *
     * Inicialmente está vacío y se actualiza
     * conforme el usuario escribe.
     */
    var email by remember {
        mutableStateOf("")
    }

    /**
     * Estado que almacena la contraseña
     * introducida por el usuario.
     *
     * Inicialmente está vacío y se actualiza
     * conforme el usuario escribe.
     */
    var password by remember {
        mutableStateOf("")
    }


    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        /**
         * Muestra el nombre de la aplicación ShowStream.         *
         * Se utiliza como título principal de la pantalla
         * de inicio de sesión, aplicando la tipografía
         * headlineLarge definida en el tema de Material Design 3.
         */
        Text(
            text = "ShowStream",
            style = MaterialTheme.typography.headlineLarge
        )

        /**
         * Campo para introducir el correo electrónico.
         * El texto introducido se almacena en el estado email.
         */
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = {
                Text("Email")
            },
            singleLine = true
        )

        /**
         * Campo para introducir la contraseña del usuario.
         *
         * El contenido se almacena en el estado password
         * y se oculta visualmente por motivos de seguridad.
         */
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = {
                Text("Contraseña")
            },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation()
        )

        /**
         * Botón para iniciar el proceso de autenticación.
         */
        Button(
            onClick = {
                // La autenticación se implementará más adelante.
            }
        ) {
            Text("Iniciar sesión")
        }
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

