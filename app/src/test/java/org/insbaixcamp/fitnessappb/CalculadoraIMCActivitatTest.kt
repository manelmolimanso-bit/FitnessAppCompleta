
package org.insbaixcamp.fitnessappb

import org.insbaixcamp.fitnessappb.utils.CalculadoraIMC
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculadoraIMCActivitatTest {

    // Test 1: Comprovem un càlcul habitual
    @Test
    fun calcularIMCCorrectament() {
        val resultat = CalculadoraIMC.calcularIMC(70.0, 170)

        assertEquals(24.22, resultat, 0.001)
    }

    // Test 2: Comprovem un altre càlcul
    @Test
    fun calcularIMCAltresValors() {
        val resultat = CalculadoraIMC.calcularIMC(85.0, 180)

        assertEquals(26.23, resultat, 0.001)
    }

    // Test 3: Comprovem un pes igual a zero
    @Test
    fun calcularIMCPesZero() {
        val resultat = CalculadoraIMC.calcularIMC(0.0, 170)

        assertEquals(0.0, resultat, 0.001)
    }

    // Test 4: Comprovem una alçada igual a zero
    @Test
    fun calcularIMCAlcadaZero() {
        val resultat = CalculadoraIMC.calcularIMC(70.0, 0)

        assertEquals(0.0, resultat, 0.001)
    }

    // Test 5: Comprovem un pes negatiu
    @Test
    fun calcularIMCPesNegatiu() {
        val resultat = CalculadoraIMC.calcularIMC(-70.0, 170)

        assertEquals(0.0, resultat, 0.001)
    }

    // Test 6: Comprovem una alçada negativa
    @Test
    fun calcularIMCAlcadaNegativa() {
        val resultat = CalculadoraIMC.calcularIMC(70.0, -170)

        assertEquals(0.0, resultat, 0.001)
    }

    // Test 7: Comprovem l'arrodoniment
    @Test
    fun calcularIMCArrodoniment() {
        val resultat = CalculadoraIMC.calcularIMC(80.0, 170)

        assertEquals(27.68, resultat, 0.001)
    }
}
