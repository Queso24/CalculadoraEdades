package com.example.actividad3.navegador

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.actividad3.edad.InicioView
import com.example.actividad3.edad.ResultadosView
import kotlinx.serialization.Serializable

@Serializable
object Inicio

@Serializable
data class Resultado(val edad: Int)

@Preview(showBackground = true)
@Composable

fun NavegacionView(){
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Inicio){


        composable<Inicio>{
            InicioView(navController)
        }

        composable<Resultado> { backStackEntry ->
            val data = backStackEntry.toRoute<Resultado>()
            ResultadosView(data.edad)
        }

    }
}