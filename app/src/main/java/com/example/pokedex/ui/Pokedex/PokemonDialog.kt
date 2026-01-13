package com.example.pokedex.ui.Pokedex

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.pokedex.data.local.entities.PokemonEntity

@Composable
fun PokemonDialog(
    show: Boolean,
    onDismiss: () -> Unit,
    pokemon: PokemonEntity
) {
    if (show) {
        // Dialog personalizado para mostrar detalles del Pokémon persistente
        Dialog(onDismissRequest = { onDismiss() }) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.Cyan),
                modifier = Modifier.padding(16.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(16.dp)
                ) {
                    // Imagen del Pokémon
                    Image(
                        painter = painterResource(id = pokemon.sprite),
                        contentDescription = pokemon.nombre,
                        modifier = Modifier.size(150.dp)
                    )

                    // Información detallada
                    Column(
                        modifier = Modifier
                            .background(Color(0xFFB2EBF2))
                            .padding(16.dp)
                    ) {
                        Row {
                            Text("Nombre: ", fontWeight = FontWeight.Bold, color = Color.Black)
                            Text(pokemon.nombre, color = Color.Black)
                        }
                        Row {
                            Text("Tipo: ", fontWeight = FontWeight.Bold, color = Color.Black)
                            Text(pokemon.tipo, color = Color.Black)
                        }
                        Row {
                            Text("Descripción: ", fontWeight = FontWeight.Bold, color = Color.Black)
                            Text(pokemon.descripcion, color = Color.Black)
                        }
                    }
                }
            }
        }
    }
}