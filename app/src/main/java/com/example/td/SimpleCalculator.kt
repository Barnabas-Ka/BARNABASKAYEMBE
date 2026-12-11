package com.example.td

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

@Composable
fun SimpleCalculatorScreen() {
    var display by remember { mutableStateOf("0") }
    var firstOperand by remember { mutableStateOf<Double?>(null) }
    var pendingOperation by remember { mutableStateOf<String?>(null) }
    var isNewInput by remember { mutableStateOf(true) }

    fun onNumberClick(number: String) {
        if (isNewInput || display == "0") {
            display = number
            isNewInput = false
        } else {
            display += number
        }
    }

    fun onOperatorClick(op: String) {
        firstOperand = display.toDoubleOrNull()
        pendingOperation = op
        isNewInput = true
    }

    fun onEqualClick() {
        val second = display.toDoubleOrNull() ?: return
        val first = firstOperand ?: return
        val res = when (pendingOperation) {
            "+" -> first + second
            "-" -> first - second
            "×" -> first * second
            "÷" -> if (second != 0.0) first / second else Double.NaN
            else -> second
        }
        display = if (res.isNaN()) "Erreur" else if (res % 1.0 == 0.0) res.toLong().toString() else res.toString()
        firstOperand = null
        pendingOperation = null
        isNewInput = true
    }

    fun onClearClick() {
        display = "0"
        firstOperand = null
        pendingOperation = null
        isNewInput = true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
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
                    text = display,
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.End,
                    maxLines = 2
                )
            }
        }

        val buttons = listOf(
            listOf("C", "±", "%", "÷"),
            listOf("7", "8", "9", "×"),
            listOf("4", "5", "6", "-"),
            listOf("1", "2", "3", "+"),
            listOf("0", ".", "=", "")
        )

        buttons.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                row.forEach { label ->
                    if (label.isNotEmpty()) {
                        val buttonColor = when (label) {
                            "=" -> MaterialTheme.colorScheme.primary
                            "C", "±", "%", "÷", "×", "-", "+" -> MaterialTheme.colorScheme.secondaryContainer
                            else -> MaterialTheme.colorScheme.surfaceContainerHighest
                        }
                        val textColor = when (label) {
                            "=" -> MaterialTheme.colorScheme.onPrimary
                            "C", "±", "%", "÷", "×", "-", "+" -> MaterialTheme.colorScheme.onSecondaryContainer
                            else -> MaterialTheme.colorScheme.onSurface
                        }

                        Button(
                            onClick = {
                                when (label) {
                                    "C" -> onClearClick()
                                    "=" -> onEqualClick()
                                    "+", "-", "×", "÷" -> onOperatorClick(label)
                                    "±" -> {
                                        if (display.startsWith("-")) {
                                            display = display.removePrefix("-")
                                        } else if (display != "0") {
                                            display = "-$display"
                                        }
                                    }
                                    "%" -> {
                                        val valNum = display.toDoubleOrNull()
                                        if (valNum != null) {
                                            val res = valNum / 100.0
                                            display = if (res % 1.0 == 0.0) res.toLong().toString() else res.toString()
                                        }
                                    }
                                    else -> onNumberClick(label)
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(64.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text(
                                text = label,
                                fontSize = 20.sp,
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
