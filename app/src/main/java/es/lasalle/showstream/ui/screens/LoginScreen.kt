package es.lasalle.showstream.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.tooling.preview.Preview
import es.lasalle.showstream.presentation.LoginViewModel
import es.lasalle.showstream.ui.theme.ShowStreamTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.LaunchedEffect
/**
 * Pantalla de inicio de sesión de ShowStream
 * Permite introducir las credenciales y comunicarse con el servicio de autenticación.
 */
@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit = {},
    loginViewModel: LoginViewModel = viewModel()
) {
    // Observa el estado de autenticación del ViewModel.
    val uiState by loginViewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isLoginSuccessful) {
        if (uiState.isLoginSuccessful) {
            onLoginSuccess()
        }
    }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
        }
    }
    // Estado del correo electrónico.
    var email by remember { mutableStateOf("") }

    // Estado del error del correo.
    var emailError by remember { mutableStateOf<String?>(null) }

    // Estado de la contraseña.
    var password by remember { mutableStateOf("") }

    // Estado del error de la contraseña.
    var passwordError by remember { mutableStateOf<String?>(null) }

    /**
     * Comprueba si el correo tiene un formato válido.
     */
    fun isEmailValid(): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS
            .matcher(email)
            .matches()
    }
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "ShowStream",
                style = MaterialTheme.typography.headlineLarge
            )

            // Campo para introducir el correo electrónico.
            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    emailError = null
                },
                label = { Text("Email") },
                singleLine = true,
                isError = emailError != null,
                supportingText = {
                    emailError?.let {
                        Text(it)
                    }
                }
            )

            // Campo para introducir la contraseña.
            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                    passwordError = null
                },
                label = { Text("Contraseña") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                isError = passwordError != null,
                supportingText = {
                    passwordError?.let {
                        Text(it)
                    }
                }
            )

            // Botón para iniciar sesión.
            Button(
                enabled = !uiState.isLoading,
                onClick = {
                    emailError = if (isEmailValid()) {
                        null
                    } else {
                        "Introduce un correo electrónico válido"
                    }

                    passwordError = if (password.isBlank()) {
                        "Introduce una contraseña"
                    } else {
                        null
                    }

                    // Solo enviamos los datos si las validaciones son correctas.
                    if (isEmailValid() && password.isNotBlank()) {
                        loginViewModel.login(email, password)
                    }
                }
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator()
                } else {
                    Text("Iniciar sesión")
                }
            }

            // Muestra el resultado de una autenticación correcta.
            if (uiState.isLoginSuccessful) {
                Text("Inicio de sesión correcto")
            }
        }
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        )
    }

}

/**
 * Vista previa de la pantalla de inicio de sesión.
 */
@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    ShowStreamTheme {
        LoginScreen()
    }
}