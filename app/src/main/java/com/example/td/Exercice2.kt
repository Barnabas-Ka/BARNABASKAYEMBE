package com.example.td

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class ComputerProduct(val computer_type: String, val price: Double) {
    fun calculerPrixReduit(): Double {
        return when (computer_type.lowercase()) {
            "lenovo" -> price - (price * 0.20)
            "dell" -> price - (price * 0.10)
            "hp" -> price - (price * 0.15)
            "acer" -> price
            else -> price
        }
    }

    fun afficherPrix() {
        val prixFinal = calculerPrixReduit()
        println("Marque : $computer_type | Prix initial : $price $ | Prix après réduction : $prixFinal $")
    }
}

@Composable
fun Exercice2Screen() {
    val lenovo = ComputerProduct("lenovo", 800.0)
    val dell = ComputerProduct("dell", 950.0)
    val hp = ComputerProduct("hp", 700.0)
    val acer = ComputerProduct("acer", 600.0)

    val computersMap = listOf(
        mapOf("computer_type" to lenovo.computer_type, "price" to lenovo.price),
        mapOf("computer_type" to dell.computer_type, "price" to dell.price),
        mapOf("computer_type" to hp.computer_type, "price" to hp.price),
        mapOf("computer_type" to acer.computer_type, "price" to acer.price)
    )

    val productsList = computersMap.map { map ->
        ComputerProduct(
            computer_type = map["computer_type"].toString(),
            price = (map["price"] as Number).toDouble()
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "=== EXERCICE 2 : Réduction des prix d'ordinateurs ===",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        productsList.forEach { product ->
            val prixReduit = product.calculerPrixReduit()
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Marque : ${product.computer_type.uppercase()}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Prix initial : ${product.price} $",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = "Après réduction : $prixReduit $",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
        }
    }
}

fun mainExercice2() {
    val lenovo = ComputerProduct("lenovo", 800.0)
    val dell = ComputerProduct("dell", 950.0)
    val hp = ComputerProduct("hp", 700.0)
    val acer = ComputerProduct("acer", 600.0)

    val computers = listOf(
        mapOf("computer_type" to lenovo.computer_type, "price" to lenovo.price),
        mapOf("computer_type" to dell.computer_type, "price" to dell.price),
        mapOf("computer_type" to hp.computer_type, "price" to hp.price),
        mapOf("computer_type" to acer.computer_type, "price" to acer.price)
    )

    for (computer in computers) {
        val type = computer["computer_type"].toString()
        val price = (computer["price"] as Number).toDouble()
        val p = ComputerProduct(type, price)
        p.afficherPrix()
    }
}