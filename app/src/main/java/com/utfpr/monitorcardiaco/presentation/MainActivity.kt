/* While this template provides a good starting point for using Wear Compose, you can always
 * take a look at https://github.com/android/wear-os-samples/tree/main/ComposeStarter to find the
 * most up to date changes to the libraries and their usages.
 */

package com.utfpr.monitorcardiaco.presentation


import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import com.utfpr.monitorcardiaco.presentation.theme.MonitorCardiacoTheme
import com.utfpr.monitorcardiaco.ui.TelaFrequenciaCardiaca
import com.utfpr.monitorcardiaco.ui.FrequenciaCardiacaViewModel


class MainActivity  : ComponentActivity() {

    private val viewModel: FrequenciaCardiacaViewModel by viewModels()

    override fun onCreate(estadoSalvo: Bundle?) {
        super.onCreate(estadoSalvo)
        setContent {
            MonitorCardiacoTheme {
                val launcher = rememberLauncherForActivityResult(
                    ActivityResultContracts.RequestMultiplePermissions()
                ) { resultados ->
                    val concedida = resultados[Manifest.permission.BODY_SENSORS] == true
                    viewModel.aoReceberResultadoPermissao(concedida)
                }

                LaunchedEffect(Unit) {
                    launcher.launch(
                        arrayOf(
                            Manifest.permission.BODY_SENSORS,
                            "android.permission.health.READ_HEART_RATE"
                        )
                    )
                }
                TelaFrequenciaCardiaca(viewModel = viewModel)
            }
        }
    }
}