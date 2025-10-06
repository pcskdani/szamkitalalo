package com.example.szamkitalalo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SzamkitalaloApp()
        }
    }
}

@Composable
fun SzamkitalaloApp() {
    var gondoltSzam by remember { mutableStateOf(Random.nextInt(1, 101)) }
    var tipp by remember { mutableStateOf("") }
    var uzenet by remember { mutableStateOf("Tippelj egy számot 1 és 100 között!") }
    var elet by remember { mutableStateOf(5) }
    var vege by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(text = "Életek: $elet")

        OutlinedTextField(
            value = tipp,
            onValueChange = { tipp = it },
            label = { Text("Írd be a tipped") },
            enabled = !vege,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Button(
            onClick = {
                val szam = tipp.toIntOrNull()
                if (szam == null || szam !in 1..100) {
                    uzenet = "Kérlek, 1 és 100 közötti számot írj be!"
                    return@Button
                }

                if (vege) return@Button

                if (szam == gondoltSzam) {
                    uzenet = "Eltaláltad!"
                    vege = true
                } else {
                    elet--
                    if (elet == 0) {
                        uzenet = "Vesztettél! A szám $gondoltSzam volt."
                        vege = true
                    } else if (szam < gondoltSzam) {
                        uzenet = "Nagyobb számra gondoltam!"
                    } else {
                        uzenet = "Kisebb számra gondoltam!"
                    }
                }
            },
            enabled = !vege
        ) {
            Text("Tipp")
        }

        Button(onClick = {
            gondoltSzam = Random.nextInt(1, 101)
            tipp = ""
            uzenet = "Tippelj egy számot 1 és 100 között!"
            elet = 5
            vege = false
        }) {
            Text("Újrakezdés")
        }

        Text(text = uzenet)
    }
}
