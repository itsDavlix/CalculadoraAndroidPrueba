package com.example.calculadorapruebas

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculadoraTest {

    private val calculadora = Calculadora()

    @Test
    fun verificarSuma() {
        assertEquals(8.0, calculadora.sumar(5.0, 3.0), 0.001)
    }

    @Test
    fun verificarResta() {
        assertEquals(2.0, calculadora.restar(5.0, 3.0), 0.001)
    }

    @Test
    fun verificarMultiplicacion() {
        assertEquals(15.0, calculadora.multiplicar(5.0, 3.0), 0.001)
    }

    @Test
    fun verificarDivision() {
        assertEquals(2.0, calculadora.dividir(6.0, 3.0), 0.001)
    }

    @Test(expected = ArithmeticException::class)
    fun verificarDivisionPorCero() {
        calculadora.dividir(5.0, 0.0)
    }

    @Test
    fun verificarPorcentaje() {
        assertEquals(0.5, calculadora.porcentaje(50.0), 0.001)
    }

    @Test
    fun verificarCambioSigno() {
        assertEquals(-5.0, calculadora.cambiarSigno(5.0), 0.001)
        assertEquals(5.0, calculadora.cambiarSigno(-5.0), 0.001)
    }
}
