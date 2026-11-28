package com.example.apppeliculasroomcompose.presentacion

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.apppeliculasroomcompose.data.Pelicula
import com.example.apppeliculasroomcompose.viewmodel.PeliculaViewModel
import kotlinx.coroutines.launch

@Composable
fun PantallaBuscarPorAnio(viewModel: PeliculaViewModel) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var anioTexto by rememberSaveable { mutableStateOf("") }
    var resultados by remember { mutableStateOf<List<Pelicula>>(emptyList()) }
    var yaBusco by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Buscar por año",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = anioTexto,
            onValueChange = { anioTexto = it },
            label = { Text("Año") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                val anio = anioTexto.trim().toIntOrNull()
                if (anio == null || anio !in 1900..2100) {
                    Toast.makeText(
                        context,
                        "El año debe ser un número entre 1900 y 2100",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    scope.launch {
                        resultados = viewModel.buscarPorAnio(anio)
                        yaBusco = true
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buscar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (yaBusco) {
            if (resultados.isEmpty()) {
                Text(
                    text = "No hay películas registradas en ese año",
                    style = MaterialTheme.typography.bodyLarge
                )
            } else {
                val cantidad = resultados.size
                Text(
                    text = if (cantidad == 1) {
                        "Se encontró 1 película"
                    } else {
                        "Se encontraron $cantidad películas"
                    },
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(resultados, key = { it.id }) { pelicula ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = pelicula.titulo,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Género: ${pelicula.genero}",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Text(
                                    text = "Año: ${pelicula.anio}",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}