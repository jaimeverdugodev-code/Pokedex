package com.example.pokedex.ui.admin

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pokedex.data.local.entities.PokemonEntity

@Composable
fun EditPokemonDialog(
    pokemon: PokemonEntity,
    onDismiss: () -> Unit,
    onConfirm: (PokemonEntity) -> Unit
) {
    var desc by remember { mutableStateOf(pokemon.descripcion) }
    var tipo by remember { mutableStateOf(pokemon.tipo) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Editar a ${pokemon.nombre}") },
        text = {
            Column {
                OutlinedTextField(
                    value = tipo,
                    onValueChange = { tipo = it },
                    label = { Text("Tipo") }
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = desc,
                    onValueChange = { desc = it },
                    label = { Text("Descripción") },
                    maxLines = 4
                )
            }
        },
        confirmButton = {
            TextButton(onClick = {
                onConfirm(pokemon.copy(tipo = tipo, descripcion = desc))
            }) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}