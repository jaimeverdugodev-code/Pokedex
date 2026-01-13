package com.example.pokedex.ui.Pokedex

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pokedex.data.local.entities.PokemonEntity

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun FiltradoView(pokemons: List<PokemonEntity>) {
    // Agrupamos los Pokémon que vienen de Room por su campo 'tipo'
    val groupedPokemons = pokemons.groupBy { it.tipo }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        groupedPokemons.forEach { (tipo, listaPorTipo) ->
            // Cabecera pegajosa por tipo
            stickyHeader {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 32.dp, vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF00CCCC))
                ) {
                    Box(
                        modifier = Modifier.fillMaxWidth().padding(8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = tipo.uppercase(),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.Black
                        )
                    }
                }
            }

            // Items de cada categoría
            items(listaPorTipo) { pokemon ->
                var show by rememberSaveable { mutableStateOf(false) }

                Card(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .clickable { show = true },
                    colors = CardDefaults.cardColors(containerColor = getColorByType(tipo))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = pokemon.nombre,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Image(
                            painter = painterResource(id = pokemon.sprite),
                            contentDescription = pokemon.nombre,
                            modifier = Modifier.size(50.dp)
                        )
                    }
                }

                // Dialog
                PokemonDialog(
                    show = show,
                    onDismiss = { show = false },
                    pokemon = pokemon
                )
            }
        }
    }
}

// Funcion para sacar el color de cada tipo de pokemon
fun getColorByType(tipo: String): Color {
    return when (tipo.lowercase()) {
        "fuego" -> Color(0xFFFFCCBC)
        "agua" -> Color(0xFFBBDEFB)
        "planta" -> Color(0xFFC8E6C9)
        "eléctrico" -> Color(0xFFFFF9C4)
        "hada" -> Color(0xFFF8BBD0)
        "normal" -> Color(0xFFE0E0E0)
        "lucha" -> Color(0xFFFFCDD2)
        "roca" -> Color(0xFFD7CCC8)
        "fantasma" -> Color(0xFFE1BEE7)
        "psíquico" -> Color(0xFFE1BEE7)
        "tierra" -> Color(0xFFD7CCC8)
        "hielo" -> Color(0xFFB3E5FC)
        "veneno" -> Color(0xFFE1BEE7)
        "bicho" -> Color(0xFFDCE775)
        "volador" -> Color(0xFFB3E5FC)
        "dragón" -> Color(0xFFB39DDB)
        "siniestro" -> Color(0xFFCFD8DC)
        "acero" -> Color(0xFFCFD8DC)
        else -> Color(0xFFB2EBF2)
    }
}