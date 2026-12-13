
package org.insbaixcamp.fitnessappb

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.insbaixcamp.fitnessappb.ui.screen.WeightTrackingScreen
import org.insbaixcamp.fitnessappb.ui.theme.FitnessAppBTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class WeightTrackingIntegrationTest {

    // Creem la regla de testing de Compose
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun guardarPes_actualitzaIMC() {

        // Carreguem la pantalla amb dades de prova
        composeRule.setContent {
            FitnessAppBTheme {
                WeightTrackingScreen(70.0, 60.0, 170)
            }
        }

        // Introduïm un valor al camp de text
        composeRule.onNode(hasSetTextAction())
            .performTextReplacement("80")

        // Premem el botó de guardar pes
        composeRule.onNodeWithText("Guardar pes")
            .performClick()

        // Comprovem que el resultat és correcte
        composeRule.onNodeWithText("27.68 ")
            .assertIsDisplayed()
    }
}
