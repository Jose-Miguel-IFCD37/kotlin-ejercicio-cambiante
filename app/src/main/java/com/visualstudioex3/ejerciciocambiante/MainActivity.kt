package com.visualstudioex3.ejerciciocambiante

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Llamamos a nuestra pantalla principal
            PantallaMotivacional()
        }
    }
}

@Composable
fun PantallaMotivacional() {
    // 1. Creamos la variable de estado. Recuerda que mutableStateOf
    // permite que Compose redibuje la pantalla al cambiar el valor.
    var textoPantalla by remember { mutableStateOf("¡Hola, programador!") }

    // 2. Organizamos los elementos en vertical (Column) y los centramos
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 3. Mostramos el texto actual
        Text(
            text = textoPantalla,
            fontSize = 20.sp
        )

        // Espacio de separación entre el texto y el botón
        Spacer(modifier = Modifier.height(24.dp))

        // 4. Creamos el botón
        Button(onClick = {
            // Al hacer clic, cambiamos el valor de la variable de estado
            textoPantalla = "¡El éxito es la suma de pequeños esfuerzos diarios!"
        }) {
            Text(text = "Cambiar frase")
        }
    }
}
