package com.example.td

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class CalculatorState {
    var display by mutableStateOf("0")
    private var firstOperand by mutableStateOf<Double?>(null)
    private var pendingOperation by mutableStateOf<String?>(null)
    private var isNewInput by mutableStateOf(true)

    fun onAction(action: String) {
        when (action) {
            "C" -> reset()
            "=" -> calculate()
            "+", "-", "×", "÷" -> setOperator(action)
            "±" -> toggleSign()
            "%" -> applyPercentage()
            else -> appendDigit(action)
        }
    }

    private fun reset() {
        display = "0"
        firstOperand = null
        pendingOperation = null
        isNewInput = true
    }

    private fun appendDigit(digit: String) {
        if (isNewInput || display == "0") {
            display = digit
            isNewInput = false
        } else {
            display += digit
        }
    }

    private fun setOperator(op: String) {
        firstOperand = display.toDoubleOrNull()
        pendingOperation = op
        isNewInput = true
    }

    private fun calculate() {
        val second = display.toDoubleOrNull() ?: return
        val first = firstOperand ?: return
        val result = when (pendingOperation) {
            "+" -> first + second
            "-" -> first - second
            "×" -> first * second
            "÷" -> if (second != 0.0) first / second else Double.NaN
            else -> second
        }
        display = formatResult(result)
        firstOperand = null
        pendingOperation = null
        isNewInput = true
    }

    private fun toggleSign() {
        if (display.startsWith("-")) {
            display = display.removePrefix("-")
        } else if (display != "0") {
            display = "-$display"
        }
    }

    private fun applyPercentage() {
        val value = display.toDoubleOrNull() ?: return
        display = formatResult(value / 100.0)
    }

    private fun formatResult(value: Double): String {
        return when {
            value.isNaN() -> "Erreur"
            value % 1.0 == 0.0 -> value.toLong().toString()
            else -> value.toString()
        }
    }
}

@Composable
fun SimpleCalculatorScreen() {
    val state = remember { CalculatorState() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        CalculatorDisplay(text = state.display, modifier = Modifier.weight(1f))
        CalculatorKeypad(onAction = state::onAction)
    }
}

@Composable
fun CalculatorDisplay(text: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            contentAlignment = Alignment.BottomEnd
        ) {
            Text(
                text = text,
                fontSize = 44.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.End,
                maxLines = 2
            )
        }
    }
}

@Composable
fun CalculatorKeypad(onAction: (String) -> Unit) {
    val buttons = listOf(
        listOf("C", "±", "%", "÷"),
        listOf("7", "8", "9", "×"),
        listOf("4", "5", "6", "-"),
        listOf("1", "2", "3", "+"),
        listOf("0", ".", "=", "")
    )

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        buttons.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                row.forEach { label ->
                    if (label.isNotEmpty()) {
                        CalculatorButton(
                            label = label,
                            onClick = { onAction(label) },
                            modifier = Modifier.weight(1f)
                        )
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
fun CalculatorButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isOperator = label in listOf("C", "±", "%", "÷", "×", "-", "+")
    val isEqual = label == "="

    val backgroundColor: Color = when {
        isEqual -> MaterialTheme.colorScheme.primary
        isOperator -> MaterialTheme.colorScheme.secondaryContainer
        else -> MaterialTheme.colorScheme.surfaceContainerHighest
    }

    val textColor: Color = when {
        isEqual -> MaterialTheme.colorScheme.onPrimary
        isOperator -> MaterialTheme.colorScheme.onSecondaryContainer
        else -> MaterialTheme.colorScheme.onSurface
    }

    Button(
        onClick = onClick,
        modifier = modifier.height(64.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = backgroundColor),
        contentPadding = PaddingValues(0.dp)
    ) {
        Text(
            text = label,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = textColor
        )
    }
}
