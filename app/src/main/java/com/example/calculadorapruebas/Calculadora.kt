package com.example.calculadorapruebas

class Calculadora {

    fun sumar(a: Double, b: Double): Double = a + b

    fun restar(a: Double, b: Double): Double = a - b

    fun multiplicar(a: Double, b: Double): Double = a * b

    fun dividir(a: Double, b: Double): Double {
        if (b == 0.0) throw ArithmeticException("División por cero")
        return a / b
    }

    fun porcentaje(a: Double): Double = a / 100.0

    fun cambiarSigno(a: Double): Double = a * -1.0
}
