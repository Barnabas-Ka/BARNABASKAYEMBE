package com.example.exercices

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.exercices.ui.theme.ExercicesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val map = mutableMapOf("L1Info" to 350, "L2Info" to 200, "L3Info" to 100)
        map["M1Info"] = 50
        map["M2Info"] = 35
        val keys = map.keys.toList()
        val values = map.values.toList()

        val n = 5
        var fact = 1L
        for (i in 1..n) fact *= i

        val phrase = "Je suis etudiant en M1 Info a l'Universite de Mbujimayi"
        val voyellesSet = "aeiouyéèêëàâäîïôöùûüÿAEIOUYÉÈÊËÀÂÄÎÏÔÖÙÛÜŸ".toSet()
        val voyelles = phrase.filter { it.isLetter() && it in voyellesSet }.toList()
        val consonnes = phrase.filter { it.isLetter() && it !in voyellesSet }.toList()

        setContent {
            ExercicesTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("1. Map", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Type : Map<String, Int>")
                                Text("Initiale : {L1Info=350, L2Info=200, L3Info=100}")
                                Text("Modifiée : $map")
                                Text("Clés : $keys\nValeurs : $values")
                                Text("Clés : ${map.keys}\nValeurs : ${map.values}")
                                Text("Taille : ${map.size} | Clés : ${keys.size}, Valeurs : ${values.size}")
                            }
                        }

                        Text("2. Factoriel", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Text("$n! = $fact", modifier = Modifier.padding(12.dp))
                        }

                        Text("3. Voyelles et Consonnes", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Phrase : \"$phrase\"")
                                Text("Voyelles (${voyelles.size}) : $voyelles")
                                Text("Consonnes (${consonnes.size}) : $consonnes")
                            }
                        }
                    }
                }
            }
        }
    }
}