package com.example.td

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.td.ui.theme.TDTheme
import kotlin.math.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TDTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ScientificCalculatorScreen()
                }
            }
        }
    }
}

@Composable
fun ScientificCalculatorScreen() {
    var expression by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("0") }
    var isRadians by remember { mutableStateOf(false) } // false = Deg, true = Rad

    fun onButtonClick(value: String) {
        when (value) {
            "C" -> {
                expression = ""
                result = "0"
            }
            "⌫" -> {
                if (expression.isNotEmpty()) {
                    expression = expression.dropLast(1)
                }
            }
            "±" -> {
                if (expression.startsWith("-")) {
                    expression = expression.removePrefix("-")
                } else if (expression.isNotEmpty()) {
                    expression = "-$expression"
                }
            }
            "=" -> {
                if (expression.isBlank()) return
                try {
                    val evalResult = SimpleExpressionParser.eval(expression, isRadians)
                    result = if (evalResult.isNaN() || evalResult.isInfinite()) {
                        "Erreur"
                    } else if (evalResult % 1.0 == 0.0 && abs(evalResult) < 1e15) {
                        evalResult.toLong().toString()
                    } else {
                        evalResult.toString()
                    }
                } catch (_: Exception) {
                    result = "Erreur"
                }
            }
            else -> {
                expression += value
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Top Bar & Mode Toggle
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Calculatrice Scientifique",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = if (isRadians) "RAD" else "DEG",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Switch(
                    checked = isRadians,
                    onCheckedChange = { isRadians = it }
                )
            }
        }

        // Display Screen
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Bottom,
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = expression,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                    maxLines = 3,
                    textAlign = TextAlign.End
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = result,
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    textAlign = TextAlign.End
                )
            }
        }

        // Keypad Grid
        ScientificKeypad(onButtonClick = ::onButtonClick)
    }
}

@Composable
fun ScientificKeypad(
    onButtonClick: (String) -> Unit
) {
    val rows = listOf(
        listOf("sin(", "cos(", "tan(", "C", "⌫"),
        listOf("asin(", "acos(", "atan(", "log(", "ln("),
        listOf("√(", "^", "π", "e", "!"),
        listOf("(", ")", "%", "÷"),
        listOf("7", "8", "9", "×"),
        listOf("4", "5", "6", "-"),
        listOf("1", "2", "3", "+"),
        listOf("0", ".", "±", "=")
    )

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        rows.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                row.forEach { text ->
                    if (text.isNotEmpty()) {
                        val isOperator = text in listOf("÷", "×", "-", "+", "=", "C", "⌫")
                        val isFunc = text.endsWith("(") || text in listOf("^", "√(", "π", "e", "!")
                        val buttonColor = when {
                            text == "=" -> MaterialTheme.colorScheme.primary
                            isOperator -> MaterialTheme.colorScheme.secondaryContainer
                            isFunc -> MaterialTheme.colorScheme.tertiaryContainer
                            else -> MaterialTheme.colorScheme.surfaceContainerHighest
                        }
                        val textColor = when {
                            text == "=" -> MaterialTheme.colorScheme.onPrimary
                            isOperator -> MaterialTheme.colorScheme.onSecondaryContainer
                            isFunc -> MaterialTheme.colorScheme.onTertiaryContainer
                            else -> MaterialTheme.colorScheme.onSurface
                        }

                        Button(
                            onClick = { onButtonClick(text) },
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text(
                                text = text,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = textColor
                            )
                        }
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

object SimpleExpressionParser {
    fun eval(str: String, isRadians: Boolean): Double {
        val processed = str
            .replace("×", "*")
            .replace("÷", "/")
            .replace("π", PI.toString())
            .replace("e", E.toString())
            .replace("√", "sqrt")
            .replace("%", "/100")

        return object : Any() {
            var pos = -1
            var ch = 0

            fun nextChar() {
                ch = if (++pos < processed.length) processed[pos].code else -1
            }

            fun eat(charToEat: Int): Boolean {
                while (ch == ' '.code) nextChar()
                if (ch == charToEat) {
                    nextChar()
                    return true
                }
                return false
            }

            fun parse(): Double {
                nextChar()
                val x = parseExpression()
                if (pos < processed.length) throw RuntimeException("Unexpected: " + ch.toChar())
                return x
            }

            fun parseExpression(): Double {
                var x = parseTerm()
                while (true) {
                    if (eat('+'.code)) x += parseTerm()
                    else if (eat('-'.code)) x -= parseTerm()
                    else return x
                }
            }

            fun parseTerm(): Double {
                var x = parseFactor()
                while (true) {
                    if (eat('*'.code)) x *= parseFactor()
                    else if (eat('/'.code)) x /= parseFactor()
                    else if (eat('^'.code)) x = x.pow(parseFactor())
                    else return x
                }
            }

            fun parseFactor(): Double {
                if (eat('+'.code)) return parseFactor()
                if (eat('-'.code)) return -parseFactor()

                var x: Double
                val startPos = pos
                if (eat('('.code)) {
                    x = parseExpression()
                    eat(')'.code)
                } else if ((ch >= '0'.code && ch <= '9'.code) || ch == '.'.code) {
                    while ((ch >= '0'.code && ch <= '9'.code) || ch == '.'.code) nextChar()
                    x = processed.substring(startPos, pos).toDouble()
                } else if ((ch >= 'a'.code && ch <= 'z'.code) || (ch >= 'A'.code && ch <= 'Z'.code)) {
                    while ((ch >= 'a'.code && ch <= 'z'.code) || (ch >= 'A'.code && ch <= 'Z'.code)) nextChar()
                    val func = processed.substring(startPos, pos)
                    x = parseFactor()
                    val angleFactor = if (isRadians) 1.0 else PI / 180.0
                    x = when (func) {
                        "sqrt" -> sqrt(x)
                        "sin" -> sin(x * angleFactor)
                        "cos" -> cos(x * angleFactor)
                        "tan" -> tan(x * angleFactor)
                        "asin" -> {
                            val res = asin(x)
                            if (isRadians) res else res * 180.0 / PI
                        }
                        "acos" -> {
                            val res = acos(x)
                            if (isRadians) res else res * 180.0 / PI
                        }
                        "atan" -> {
                            val res = atan(x)
                            if (isRadians) res else res * 180.0 / PI
                        }
                        "log" -> log10(x)
                        "ln" -> ln(x)
                        else -> throw RuntimeException("Unknown function: $func")
                    }
                } else {
                    throw RuntimeException("Unexpected: " + ch.toChar())
                }

                if (eat('!'.code)) {
                    x = factorial(x.toLong()).toDouble()
                }

                return x
            }

            fun factorial(n: Long): Long {
                if (n <= 1) return 1
                return n * factorial(n - 1)
            }
        }.parse()
    }
}
