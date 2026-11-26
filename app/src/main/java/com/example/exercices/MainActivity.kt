package com.example.exercices

import android.os.Bundle
import androidx.activity.ComponentActivity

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
        for (i in 1..n) {
            fact *= i
        }

        val phrase = "Je suis etudiant en M1 Info a l'Universite de Mbujimayi"
        val voyellesSet = "aeiouyéèêëàâäîïôöùûüÿAEIOUYÉÈÊËÀÂÄÎÏÔÖÙÛÜŸ".toSet()
        val voyelles = mutableListOf<Char>()
        val consonnes = mutableListOf<Char>()
        for (c in phrase) {
            if (c.isLetter()) {
                if (c in voyellesSet) voyelles.add(c) else consonnes.add(c)
            }
        }
    }
}