package com.utfpr.monitorcardiaco.ui

enum class StatusFrequencia { BAIXA, NORMAL, ELEVADA, SEM_LEITURA }

data class EstadoTelaCardiaca(
    val bpm: Float = 0f,
    val status: StatusFrequencia = StatusFrequencia.SEM_LEITURA,
    val permissaoConcedida: Boolean = false,
    val sensorDisponivel: Boolean = true
)
