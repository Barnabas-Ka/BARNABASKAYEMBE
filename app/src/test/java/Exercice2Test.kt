package com.example.td.ex2

import org.junit.Test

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

fun main() {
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

class Exercice2Test {
    @Test
    fun runExercice2() {
        main()
    }
}
