//Autor: Urday Jerí, Joel Robert
//Fecha creación: 20 de mayo de 2026
//Fecha última modificación: 20 de mayo de 2026

package com.example.miniproyecto.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.miniproyecto.R
import com.example.miniproyecto.viewmodel.GameViewModel

//Despliega los resultados del juego, el puntaje récord y el listado del historial, mediante un LazyColumn
@Composable
fun ResultScreen(navController: NavController, viewModel: GameViewModel) {
    val score by viewModel.score.collectAsState()
    val highScore by viewModel.highScore.collectAsState()
    val historial by viewModel.historial.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 24.dp)
        ) {
            Text(
                text = stringResource(id = R.string.final_score_label, score),
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = stringResource(id = R.string.high_score_label, highScore),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(id = R.string.history_title),
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(historial) { partida ->
                    Text(
                        text = stringResource(id = R.string.partida_item, partida.id, partida.puntaje),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }

        Button(
            onClick = {
                viewModel.startGame()
                navController.navigate("game") {
                    popUpTo("welcome") { inclusive = false }
                }
            },
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp)
        ) {
            Text(text = stringResource(id = R.string.btn_restart))
        }
    }
}