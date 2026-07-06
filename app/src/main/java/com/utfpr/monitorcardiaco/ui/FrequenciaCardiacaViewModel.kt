package com.utfpr.monitorcardiaco.ui

import android.app.Application
import android.os.VibrationEffect
import android.os.Vibrator
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.utfpr.monitorcardiaco.dados.RepositorioSensorCardiaco
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FrequenciaCardiacaViewModel(aplicacao: Application) : AndroidViewModel(aplicacao) {

    private val repositorio = RepositorioSensorCardiaco(aplicacao)
    private val vibrador = aplicacao.getSystemService(Vibrator::class.java)

    private val _estadoTela = MutableStateFlow(
        EstadoTelaCardiaca(sensorDisponivel = repositorio.possuiSensor())
    )
    val estadoTela: StateFlow<EstadoTelaCardiaca> = _estadoTela.asStateFlow()

    fun aoReceberResultadoPermissao(concedida: Boolean) {
        _estadoTela.value = _estadoTela.value.copy(permissaoConcedida = concedida)
        if (concedida) iniciarLeitura()
    }

    private fun iniciarLeitura() {
        viewModelScope.launch {
            repositorio.observarFrequenciaCardiaca().collect { bpm ->
                val status = classificar(bpm)
                _estadoTela.value = _estadoTela.value.copy(bpm = bpm, status = status)

                // Interação/decisão: vibra quando está elevada
                if (status == StatusFrequencia.ELEVADA) {
                    vibrador?.vibrate(
                        VibrationEffect.createOneShot(300, VibrationEffect.DEFAULT_AMPLITUDE)
                    )
                }
            }
        }
    }

    private fun classificar(bpm: Float): StatusFrequencia = when {
        bpm <= 0f -> StatusFrequencia.SEM_LEITURA
        bpm < 60f -> StatusFrequencia.BAIXA
        bpm <= 100f -> StatusFrequencia.NORMAL
        else -> StatusFrequencia.ELEVADA
    }
}