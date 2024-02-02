package com.example.corrutinas.Pantalla

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import com.example.corrutinas.Modelo.VModel

@Composable
fun botones(VModel: VModel) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row {
            Button(
                onClick = { VModel.cambiaColor() }, colors =
                if (VModel.isButtonClicked) ButtonDefaults.buttonColors(Color.Blue)
                else ButtonDefaults.buttonColors(Color.Red)
            ) {
                Text(text = "Cambiar color")
            }
        }
        Row {
            Text(text = VModel.llamadasText)
        }
        Row {
            Button(onClick = { VModel.bloqueoApp() }) {
            }
        }
    }
}
