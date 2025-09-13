package com.example.login

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable

import com.example.login.ui.theme.LoginTheme
import com.example.login.view.Home
import com.example.login.view.TelaLogin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "Home"){
                    composable(route = "Home"){ Home(navController) }
                    composable(route = "TelaLogin"){ TelaLogin(navController) }
                }
            }
        }
    }
}
