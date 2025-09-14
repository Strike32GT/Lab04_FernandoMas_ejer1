package com.example.lab04_fernandomas

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp


@Composable
fun LabelAndField(
    value: String,
    onValueChange: (String)->Unit,
    label:String,
    placeholder: String,
    keyboardType: KeyboardType=KeyboardType.Text,
    modifier: Modifier= Modifier
)
{
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = {Text(label)},
        placeholder = {Text(placeholder)},
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        modifier = modifier.fillMaxWidth()
    )
}


@Composable
fun RegistroScreen() {
    var nombre by rememberSaveable { mutableStateOf("") }
    var correo by rememberSaveable { mutableStateOf("") }
    var suscrito by rememberSaveable { mutableStateOf(false) }
    var resultado by rememberSaveable { mutableStateOf("") }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Text(
            text = "registro rapido",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))


        LabelAndField(
            value = nombre,
            onValueChange = {nombre=it},
            label = "Nombre",
            placeholder = "Ingrese su nombre",
        )

        LabelAndField(
            value = correo,
            onValueChange = {correo=it},
            label = "Correo",
            placeholder = "ejemplo@gmail.com",
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row (
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ){
            Switch(
                checked = suscrito,
                onCheckedChange = {suscrito=it}
            )
            Text(
                text = "Suscribirme al boletin",
                modifier= Modifier.padding(start= 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                resultado = if (nombre.isBlank() || correo.isBlank()){
                    "Completa todos los campos"
                }else{
                    "Registrado: $nombre (${if (suscrito) "Con boletín" else "Sin boletín"})"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Resultado",
            style = MaterialTheme.typography.titleMedium
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.secondaryContainer)
                .border(1.dp,MaterialTheme.colorScheme.outline)
                .padding(12.dp)
        )
        {
            Text(
                text = resultado,
                modifier = Modifier.padding(12.dp),
                style=MaterialTheme.typography.bodyLarge
            )
        }
    }
}
