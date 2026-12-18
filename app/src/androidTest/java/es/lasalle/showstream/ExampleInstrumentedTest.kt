package es.lasalle.showstream

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.Assert.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performClick
import org.junit.Rule
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onAllNodesWithText
import org.junit.After
import es.lasalle.showstream.data.local.SessionManager

@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {

    /**
     * Regla que inicia MainActivity y permite interactuar
     * con los elementos de la interfaz durante la prueba.
     */
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun useAppContext() {
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        assertEquals("es.lasalle.showstream", appContext.packageName)
    }
    /**
     * Comprueba que un usuario con credenciales válidas
     * puede iniciar sesión y acceder al catálogo de series.
     */
    @Test
    fun alIniciarSesionCorrectamenteSeMuestraElCatalogo() {
        // Esperamos a que termine el Splash y aparezca la pantalla de Login.
        composeTestRule.waitUntil(10_000) {
            composeTestRule
                .onAllNodesWithText("Email")
                .fetchSemanticsNodes()
                .isNotEmpty()
        }

        // Escribimos el correo electrónico indicado en el enunciado.
        composeTestRule
            .onNodeWithText("Email")
            .performTextInput("admin@lasalle.es")

        // Introducimos la contraseña válida.
        composeTestRule
            .onNodeWithText("Contraseña")
            .performTextInput("admin1234")

        // Pulsamos el botón para iniciar sesión.
        composeTestRule
            .onNodeWithText("Iniciar sesión")
            .performClick()

        // Esperamos a que aparezca el catálogo después de autenticar.
        composeTestRule.waitUntil(30_000) {
            composeTestRule
                .onAllNodesWithText("Cerrar sesión")
                .fetchSemanticsNodes()
                .isNotEmpty()
        }

        // Comprobamos que el botón de cerrar sesión está visible.
        composeTestRule
            .onNodeWithText("Cerrar sesión")
            .assertIsDisplayed()
    }
    /**
     * Limpia la sesión de prueba al finalizar el test
     * para evitar que afecte a futuras ejecuciones.
     */
    @After
    fun limpiarSesionDePrueba() {
        val context = InstrumentationRegistry
            .getInstrumentation()
            .targetContext

        SessionManager(context).clearSession()
    }
}
