package com.utfpr.monitorcardiaco.ui
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Icon
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text

@Composable
fun TelaFrequenciaCardiaca(viewModel: FrequenciaCardiacaViewModel) {
    val estado by viewModel.estadoTela.collectAsState()

    val (corTexto, mensagem) = when (estado.status) {
        StatusFrequencia.BAIXA -> Color.Cyan to "Frequência baixa"
        StatusFrequencia.NORMAL -> Color.Green to "Normal"
        StatusFrequencia.ELEVADA -> Color.Red to "Frequência elevada!"
        StatusFrequencia.SEM_LEITURA -> Color.Gray to "Aguardando leitura..."
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (!estado.permissaoConcedida) {
            Text(text = "Permissão de sensor necessária", textAlign = TextAlign.Center)
        } else if (!estado.sensorDisponivel) {
            Text(text = "Sensor não disponível", textAlign = TextAlign.Center)
        } else {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Filled.Favorite,
                    contentDescription = "Coração",
                    tint = corTexto,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${estado.bpm.toInt()} BPM",
                    style = MaterialTheme.typography.title1
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = mensagem, color = corTexto)
            }
        }
    }
}


