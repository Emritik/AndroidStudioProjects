package com.example.jetpackcompose

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute

@Composable
fun NavHostApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = routs.Login) {
        composable <routs.Login> {
            LoginUi(navController)
        }
        composable <routs.Details> {
            val data = it.toRoute<routs.Details>()
            DetailsScreenUI(navController,name = data.name, email = data.email)
        }
    }
}