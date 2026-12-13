
package org.insbaixcamp.fitnessappb

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.insbaixcamp.fitnessappb.data.SharedPreferencesManager
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import java.util.UUID

@RunWith(AndroidJUnit4::class)
class PreferencesIntegrationTest {

    @Test
    fun guardarIRecuperarPes() {

        // Obtenim el context de l'aplicació
        val context = InstrumentationRegistry
            .getInstrumentation().targetContext

        // Obtenim el gestor de preferències
        val manager = SharedPreferencesManager
            .getInstance(context)

        // Creem una clau única per a la prova
        val clau = "test_pes_${UUID.randomUUID()}"

        try {

            // Guardem una dada de prova
            manager.putFloat(clau, 72.5f)

            // Recuperem la dada guardada
            val resultat = manager.getFloat(clau)

            // Comprovem que el resultat és correcte
            assertEquals(72.5f, resultat, 0.001f)

        } finally {

            // Eliminem les dades de la prova
            context.getSharedPreferences("fitness_app_prefs", 0)
                .edit()
                .remove(clau)
                .commit()
        }
    }
}
