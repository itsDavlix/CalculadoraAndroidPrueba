package com.example.calculadorapruebas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadorapruebas.ui.theme.CalculadoraPruebasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraPruebasTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color(0xFF1C1C1C) // Fondo oscuro estilo iOS/Moderno
                ) { innerPadding ->
                    PantallaCalculadora(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun PantallaCalculadora(modifier: Modifier = Modifier) {
    val calculadora = remember { Calculadora() }
    var display by remember { mutableStateOf("0") }
    var formula by remember { mutableStateOf("") }
    var primerOperando by remember { mutableStateOf<Double?>(null) }
    var operacionActual by remember { mutableStateOf<String?>(null) }
    var esperandoSegundoOperando by remember { mutableStateOf(false) }

    fun formatResultado(valor: Double): String {
        return if (valor % 1 == 0.0) valor.toLong().toString() else valor.toString()
    }

    fun onDigitClick(digit: String) {
        if (esperandoSegundoOperando || display == "0") {
            display = digit
            esperandoSegundoOperando = false
        } else {
            if (display.length < 12) { // Limitar longitud
                display += digit
            }
        }
    }

    fun onDecimalClick() {
        if (esperandoSegundoOperando) {
            display = "0."
            esperandoSegundoOperando = false
        } else if (!display.contains(".")) {
            display += "."
        }
    }

    fun onOperacionClick(op: String) {
        val valorActual = display.toDoubleOrNull() ?: 0.0
        if (primerOperando == null) {
            primerOperando = valorActual
            formula = "${formatResultado(valorActual)} $op"
        } else if (operacionActual != null && !esperandoSegundoOperando) {
            // Permitir encadenar operaciones sin dar al igual
            val segundo = valorActual
            val result = when (operacionActual) {
                "+" -> calculadora.sumar(primerOperando!!, segundo)
                "-" -> calculadora.restar(primerOperando!!, segundo)
                "*" -> calculadora.multiplicar(primerOperando!!, segundo)
                "/" -> try { calculadora.dividir(primerOperando!!, segundo) } catch(e:Exception) { null }
                else -> segundo
            }
            if (result != null) {
                primerOperando = result
                display = formatResultado(result)
                formula = "${formatResultado(result)} $op"
            } else {
                display = "Error"
                primerOperando = null
                formula = ""
            }
        } else {
            formula = "${formatResultado(primerOperando!!)} $op"
        }
        operacionActual = op
        esperandoSegundoOperando = true
    }

    fun onEqualClick() {
        val segundoOperando = display.toDoubleOrNull() ?: 0.0
        if (primerOperando != null && operacionActual != null) {
            try {
                val resultado = when (operacionActual) {
                    "+" -> calculadora.sumar(primerOperando!!, segundoOperando)
                    "-" -> calculadora.restar(primerOperando!!, segundoOperando)
                    "*" -> calculadora.multiplicar(primerOperando!!, segundoOperando)
                    "/" -> calculadora.dividir(primerOperando!!, segundoOperando)
                    else -> segundoOperando
                }
                display = formatResultado(resultado)
                formula = ""
                primerOperando = null
                operacionActual = null
                esperandoSegundoOperando = true
            } catch (e: Exception) {
                display = "Error"
                formula = ""
                primerOperando = null
                operacionActual = null
            }
        }
    }

    fun onClearClick() {
        display = "0"
        formula = ""
        primerOperando = null
        operacionActual = null
        esperandoSegundoOperando = false
    }

    fun onSignClick() {
        val valor = display.toDoubleOrNull() ?: 0.0
        display = formatResultado(calculadora.cambiarSigno(valor))
    }

    fun onPercentClick() {
        val valor = display.toDoubleOrNull() ?: 0.0
        display = formatResultado(calculadora.porcentaje(valor))
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Bottom
    ) {
        // Display Area
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = formula,
                color = Color.Gray,
                fontSize = 20.sp,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = display,
                color = Color.White,
                fontSize = 70.sp,
                fontWeight = FontWeight.Light,
                textAlign = TextAlign.End,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("resultado"),
                lineHeight = 80.sp
            )
        }

        // Keypad
        val rows = listOf(
            listOf("C" to Color.LightGray, "+/-" to Color.LightGray, "%" to Color.LightGray, "/" to Color(0xFFFF9F0A)),
            listOf("7" to Color(0xFF333333), "8" to Color(0xFF333333), "9" to Color(0xFF333333), "*" to Color(0xFFFF9F0A)),
            listOf("4" to Color(0xFF333333), "5" to Color(0xFF333333), "6" to Color(0xFF333333), "-" to Color(0xFFFF9F0A)),
            listOf("1" to Color(0xFF333333), "2" to Color(0xFF333333), "3" to Color(0xFF333333), "+" to Color(0xFFFF9F0A)),
            listOf("0" to Color(0xFF333333), "." to Color(0xFF333333), "=" to Color(0xFFFF9F0A))
        )

        rows.forEach { row ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                row.forEach { (label, color) ->
                    val isZero = label == "0"
                    val textColor = if (color == Color.LightGray) Color.Black else Color.White
                    
                    Button(
                        onClick = {
                            when (label) {
                                "C" -> onClearClick()
                                "+/-" -> onSignClick()
                                "%" -> onPercentClick()
                                "=" -> onEqualClick()
                                "." -> onDecimalClick()
                                in listOf("+", "-", "*", "/") -> onOperacionClick(label)
                                else -> onDigitClick(label)
                            }
                        },
                        modifier = Modifier
                            .weight(if (isZero) 2.1f else 1f)
                            .aspectRatio(if (isZero) 2.1f else 1f),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(containerColor = color),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text(
                            text = label,
                            fontSize = if (label.length > 1 && label != "+/-") 22.sp else 30.sp,
                            color = textColor,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF1C1C1C)
@Composable
fun PantallaCalculadoraPreview() {
    CalculadoraPruebasTheme {
        PantallaCalculadora()
    }
}
