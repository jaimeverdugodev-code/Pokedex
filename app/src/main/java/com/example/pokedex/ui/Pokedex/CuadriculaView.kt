package com.example.pokedex.ui.Pokedex

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pokedex.data.local.entities.PokemonEntity

@Composable
fun CuadriculaView(pokemons: List<PokemonEntity>) {
    // LazyVerticalGrid muestra Pokémon de la base de datos en una cuadrícula de 3 columnas
    LazyVerticalGrid(
        modifier = Modifier.padding(8.dp),
        columns = GridCells.Fixed(3),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(pokemons) { pokemon ->
            var show by rememberSaveable { mutableStateOf(false) }

            Card(
                modifier = Modifier.clickable { show = true },
                colors = CardDefaults.cardColors(containerColor = Color(0xFFB2EBF2))
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(8.dp)
                ) {
                    Image(
                        painter = painterResource(id = pokemon.sprite),
                        contentDescription = pokemon.nombre,
                        modifier = Modifier.size(80.dp)
                    )
                    Text(
                        text = pokemon.nombre,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Black
                    )
                }
            }

            // Llamada al diálogo
            PokemonDialog(
                show = show,
                onDismiss = { show = false },
                pokemon = pokemon
            )
        }
    }
}