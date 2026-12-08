package com.example.td
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.td.ui.theme.TDTheme

data class Product(
    val nom: String,
    val prix: Any,
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TDTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen()
                }
            }
        }
    }
}

@Composable
fun MainScreen() {
    var selectedTab by remember { mutableIntStateOf(1) } // Default to Exercice 2

    Column(modifier = Modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = selectedTab) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("Exercice 1") }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("Exercice 2") }
            )
        }
        when (selectedTab) {
            0 -> ProductScreen()
            1 -> Exercice2Screen()
        }
    }
}

@Composable
fun ProductScreen() {
    val produitsMapList = listOf(
        mapOf("nom" to "voiture", "prix" to 55000),
        mapOf("nom" to "moto", "prix" to 1280),
        mapOf("nom" to "vélo", "prix" to 275),
        mapOf("nom" to "bus", "prix" to 71000),
    )
    val produitsCas1 = produitsMapList.map { map ->
        Product(
            nom = map["nom"].toString(),
            prix = map["prix"] ?: 0
        )
    }
    val mapProduits = mapOf(
        "nom" to listOf("voiture", "moto", "vélo", "bus"),
        "prix" to listOf(55000, 1280, 275, 71000)
    )
    val noms = mapProduits["nom"] as List<*>
    val prixListe = mapProduits["prix"] as List<*>
    val produitsCas2 = noms.indices.map { i ->
        Product(
            nom = noms[i].toString(),
            prix = prixListe[i] ?: 0
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ProductSection(
            title = "=== CAS 1 : Parcourir une liste de Maps ===",
            produits = produitsCas1
        )

        Spacer(modifier = Modifier.height(8.dp))

        ProductSection(
            title = "=== CAS 2 : Parcourir une Map avec clés 'nom' et 'prix' ===",
            produits = produitsCas2
        )
    }
}

@Composable
fun ProductSection(title: String, produits: List<Product>) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        produits.forEach { produit ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Produit : ${produit.nom.replaceFirstChar { it.uppercase() }}",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "Prix : ${produit.prix} €",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }
    }
}

fun main() {
    val produits = listOf(
        mapOf("nom" to "voiture", "prix" to 55000),
        mapOf("nom" to "moto", "prix" to 1280),
        mapOf("nom" to "vélo", "prix" to 275),
        mapOf("nom" to "bus", "prix" to 71000),
    )
    println("=== CAS 1 : Parcourir une liste de Maps ===")
    for (map in produits) {
        val produit = Product(
            nom = map["nom"].toString(),
            prix = map["prix"] ?: 0
        )
        println("Produit : ${produit.nom} | Prix : ${produit.prix} €")
    }

    val mapProduits = mapOf(
        "nom" to listOf("voiture", "moto", "vélo", "bus"),
        "prix" to listOf(55000, 1280, 275, 71000)
    )
    println("\n=== CAS 2 : Parcourir une Map avec clés 'nom' et 'prix' ===")
    val noms = mapProduits["nom"] as List<*>
    val prixListe = mapProduits["prix"] as List<*>

    for (i in noms.indices) {
        val produit = Product(
            nom = noms[i].toString(),
            prix = prixListe[i] ?: 0
        )
        println("Produit : ${produit.nom} | Prix : ${produit.prix} €")
    }
}
