package com.utfpr.monitorcardiaco.dados
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow


class RepositorioSensorCardiaco (contexto: Context) {

    private val gerenciadorSensores =
        contexto.getSystemService(Context.SENSOR_SERVICE) as SensorManager

    private val sensorCardiaco: Sensor? =
        gerenciadorSensores.getDefaultSensor(Sensor.TYPE_HEART_RATE)

    fun possuiSensor(): Boolean = sensorCardiaco != null

    // Flow que emite o BPM toda vez que o sensor reporta um novo valor
    fun observarFrequenciaCardiaca(): Flow<Float> = callbackFlow {
        val listener = object : SensorEventListener {
            override fun onSensorChanged(evento: SensorEvent) {
                android.util.Log.d("SensorCardiaco", "Valor recebido: ${evento.values[0]}")
                trySend(evento.values[0])
            }
            override fun onAccuracyChanged(sensor: Sensor?, acuracia: Int) {}
        }

        sensorCardiaco?.let {
            gerenciadorSensores.registerListener(listener, it, SensorManager.SENSOR_DELAY_UI)
        }

        awaitClose {
            gerenciadorSensores.unregisterListener(listener)
        }
    }
}