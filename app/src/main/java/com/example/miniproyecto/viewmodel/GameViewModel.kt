//Autor: Urday Jerí, Joel Robert
//Fecha creación: 20 de mayo de 2026
//Fecha última modificación: 20 de mayo de 2026

package com.example.miniproyecto.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.miniproyecto.model.Partida
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

class GameViewModel(application: Application) : AndroidViewModel(application) {

    //Manejo de SharedPreferences para la persistencia del puntaje máximo
    private val sharedPreferences = application.getSharedPreferences("juego_colores_prefs", Context.MODE_PRIVATE)

    val listaColores = listOf("Rojo", "Verde", "Azul", "Amarillo", "Morado", "Naranja")

    private val _score = MutableStateFlow(0)
    val score: StateFlow<Int> = _score

    private val _timeLeft = MutableStateFlow(30)
    val timeLeft: StateFlow<Int> = _timeLeft

    private val _targetColor = MutableStateFlow("")
    val targetColor: StateFlow<String> = _targetColor

    private val _highScore = MutableStateFlow(0)
    val highScore: StateFlow<Int> = _highScore

    private val _gameEnded = MutableStateFlow(false)
    val gameEnded: StateFlow<Boolean> = _gameEnded

    private val _historial = MutableStateFlow<List<Partida>>(emptyList())
    val historial: StateFlow<List<Partida>> = _historial

    private var timerJob: Job? = null
    private var partidaCount = 0

    init {
        _highScore.value = sharedPreferences.getInt("high_score", 0)
    }

    fun startGame() {
        _score.value = 0
        _timeLeft.value = 30
        _gameEnded.value = false
        siguienteColor()
        startTimer()
    }

    private fun siguienteColor() {
        val indexAleatorio = Random.nextInt(listaColores.size)
        _targetColor.value = listaColores[indexAleatorio]
    }

    //Cuenta regresiva de 30 segundos controlada mediante corrutinas (delay)
    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_timeLeft.value > 0) {
                delay(1000)
                _timeLeft.value -= 1
            }
            finalizarJuego()
        }
    }

    fun verificarRespuesta(colorSeleccionado: String) {
        if (!_gameEnded.value && _timeLeft.value > 0) {
            if (colorSeleccionado == _targetColor.value) {
                _score.value += 1
            } else {
                //Funcionalidad adicional: Penalización
                _timeLeft.value = (_timeLeft.value - 2).coerceAtLeast(0)
            }
            siguienteColor()
        }
    }

    private fun finalizarJuego() {
        _gameEnded.value = true
        partidaCount++

        val nuevaPartida = Partida(id = partidaCount, puntaje = _score.value)
        _historial.value = _historial.value + nuevaPartida

        //Guarda el nuevo récord histórico de forma permanente si corresponde
        if (_score.value > _highScore.value) {
            _highScore.value = _score.value
            sharedPreferences.edit().putInt("high_score", _score.value).apply()
        }
    }
}