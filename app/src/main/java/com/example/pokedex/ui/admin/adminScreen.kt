package com.example.pokedex.ui.admin

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.pokedex.data.local.entities.PokemonEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminScreen(
    onLogout: () -> Unit,
    onNavigateToPokedex: () -> Unit,
    viewModel: AdminViewModel = hiltViewModel()
) {
    val pokemons by viewModel.pokemonList.collectAsState(initial = emptyList())
    var pokemonParaEditar by remember { mutableStateOf<PokemonEntity?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Panel Admin") },
                actions = {
                    // Botón para ir a ver la Pokedex
                    IconButton(onClick = onNavigateToPokedex) {
                        Icon(Icons.Default.List, contentDescription = "Ver Pokedex")
                    }
                    IconButton(onClick = onLogout) {
                        Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = "Salir")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(pokemons) { pokemon ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = pokemon.sprite), // Cambiado 'sprite' a 'imagen'
                            contentDescription = null,
                            modifier = Modifier.size(60.dp)
                        )
                        Column(modifier = Modifier.weight(1f).padding(start = 16.dp)) {
                            Text(text = pokemon.nombre, fontWeight = FontWeight.ExtraBold)
                            Text(text = "Tipo: ${pokemon.tipo}", style = MaterialTheme.typography.bodySmall)
                        }
                        IconButton(onClick = { pokemonParaEditar = pokemon }) {
                            Icon(Icons.Default.Edit, contentDescription = "Editar", tint = Color(0xFFFF4500))
                        }
                    }
                }
            }
        }

        // Diálogo de edición
        pokemonParaEditar?.let { pokemon ->
            EditPokemonDialog(
                pokemon = pokemon,
                onDismiss = { pokemonParaEditar = null },
                onConfirm = { updatedPokemon ->
                    viewModel.updatePokemon(updatedPokemon)
                    pokemonParaEditar = null
                }
            )
        }
    }
}