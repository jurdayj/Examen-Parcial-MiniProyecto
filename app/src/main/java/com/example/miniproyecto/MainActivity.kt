//Autor: Urday Jerí, Joel Robert
//Fecha creación: 20 de mayo de 2026
//Fecha última modificación: 20 de mayo de 2026

package com.example.miniproyecto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.miniproyecto.ui.AppNavigation
import com.example.miniproyecto.ui.theme.MiniProyectoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiniProyectoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    //Punto de entrada principal que carga el grafo de pantallas, respetando los márgenes del sistema
                    AppNavigation(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}