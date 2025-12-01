package com.example.evaluacion3app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.evaluacion3app.ui.PantallaDetalle
import com.example.evaluacion3app.ui.PantallaInicio
import com.example.evaluacion3app.ui.PantallaListado
import com.example.evaluacion3app.viewmodel.AppViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val viewModel: AppViewModel = viewModel()

            NavHost(navController = navController, startDestination = "inicio") {
                composable("inicio") {
                    PantallaInicio(viewModel, navController)
                }
                composable("listado") {
                    PantallaListado(viewModel, navController)
                }
                composable("detalle") {
                    PantallaDetalle(viewModel, navController)
                }
            }
        }
    }
}