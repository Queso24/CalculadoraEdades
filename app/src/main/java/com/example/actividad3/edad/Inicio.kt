package com.example.actividad3.edad

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.actividad3.navegador.Resultado

@Composable

fun InicioView(navController: NavHostController) {
    var nacimiento by remember { mutableStateOf("") }
    val fecha = 2026
    var mensajeError by remember { mutableStateOf("") }

    Scaffold(
        floatingActionButtonPosition = FabPosition.Center,
        floatingActionButton = {
            FloatingActionButton(onClick = {
                val nacimientoint = nacimiento.toIntOrNull()

                if (nacimientoint != null) {
                    val edadCalc = fecha - nacimientoint
                    navController.navigate(Resultado(edad = edadCalc))
                } else {
                    mensajeError = "Ingresa un año válido"
                }
            },
                modifier = Modifier.padding(bottom = 180.dp)) {
                Icon(Icons.Default.Calculate, contentDescription = "")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Ingresa tu año de nacimiento")

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = nacimiento,
                onValueChange = { nacimiento = it },
            )

            Spacer(modifier = Modifier.height(160.dp))

            Text(mensajeError, color = Color.Red, fontSize = 12.sp)
        }
    }
}