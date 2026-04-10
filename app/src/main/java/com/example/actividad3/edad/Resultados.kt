package com.example.actividad3.edad

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.actividad3.R

@Composable
fun ResultadosView(edad: Int) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Tu edad es: $edad años",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                val (mensaje, imagen) = when {
                    edad < 0 -> "Ni has nacido..." to R.drawable.emoji
                    edad <= 14 -> "Menor de edad" to R.drawable.nino
                    edad == 15 -> "Mayor de edad en Indonesia pero no en México" to R.drawable.joven
                    edad == 16 -> "Mayor de edad en Cuba pero no en México" to R.drawable.joven
                    edad == 17 -> "Mayor de edad en Corea del Norte pero no en México" to R.drawable.joven
                    edad == 18 -> "Mayor de edad en México y gran parte de Latinoamérica" to R.drawable.joven
                    edad == 19 -> "Mayor de edad en Corea del Sur" to R.drawable.joven
                    edad == 20 -> "Mayor de edad en Japón" to R.drawable.joven
                    edad in 21..59 -> "Mayor de edad en USA y posiblemente en todo el mundo" to R.drawable.joven
                    edad in 60..64 -> "Eres de la tercera edad" to R.drawable.anciano
                    edad >= 65 -> "Ya te puedes jubilar" to R.drawable.anciano
                    else -> "Eres un adulto" to R.drawable.adulto
                }

                Image(
                    painter = painterResource(id = imagen),
                    contentDescription = "",
                    modifier = Modifier.size(150.dp)
                )

                Text(
                    text = mensaje,
                    textAlign = TextAlign.Center,
                    fontSize = 18.sp,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}