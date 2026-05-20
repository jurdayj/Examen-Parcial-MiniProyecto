//Autor: Urday Jerí, Joel Robert
//Fecha creación: 20 de mayo de 2026
//Fecha última modificación: 20 de mayo de 2026

package com.example.miniproyecto.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.miniproyecto.R
import com.example.miniproyecto.ui.theme.*
import com.example.miniproyecto.viewmodel.GameViewModel

//Controla la pantalla principal del juego, mostrando el color objetivo, el tiempo y los botones de respuesta
@Composable
fun GameScreen(navController: NavController, viewModel: GameViewModel) {
    val score by viewModel.score.collectAsState()
    val timeLeft by viewModel.timeLeft.collectAsState()
    val targetColor by viewModel.targetColor.collectAsState()
    val gameEnded by viewModel.gameEnded.collectAsState()

    val mapaColores = mapOf(
        "Rojo" to GameRed,
        "Verde" to GameGreen,
        "Azul" to GameBlue,
        "Amarillo" to GameYellow,
        "Morado" to GamePurple,
        "Naranja" to GameOrange
    )

    //Escucha el estado del juego
    LaunchedEffect(gameEnded) {
        if (gameEnded) {
            navController.navigate("result") {
                popUpTo("welcome") { inclusive = false }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(id = R.string.score_label, score),
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = stringResource(id = R.string.timer_label, timeLeft),
                style = MaterialTheme.typography.titleLarge,
                color = if (timeLeft <= 5) Color.Red else Color.Unspecified
            )
        }

        Box(
            modifier = Modifier
                .size(180.dp)
                .background(mapaColores[targetColor] ?: Color.Gray, shape = MaterialTheme.shapes.medium)
        )

        Column(
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            viewModel.listaColores.chunked(2).forEach { parDeColores ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    parDeColores.forEach { colorNombre ->
                        Button(
                            onClick = { viewModel.verificarRespuesta(colorNombre) },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = mapaColores[colorNombre] ?: Color.Gray
                            )
                        ) {
                            Text(text = colorNombre, color = Color.White)
                        }
                    }
                }
            }
        }
    }
}