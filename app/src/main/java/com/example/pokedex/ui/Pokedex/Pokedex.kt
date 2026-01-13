package com.example.pokedex.ui.Pokedex

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.pokedex.R
import com.example.pokedex.model.Pokemons

@Composable
fun Pokedex(
    modifier: Modifier = Modifier,
    role: String = "USER",
    onNavigateToAdmin: () -> Unit,
    onLogout: () -> Unit,
    viewModel: PokedexViewModel = hiltViewModel()
) {
    val context = LocalContext.current

    // Obtenemos la lista reactiva de la Base de Datos
    val pokemonsFromDb by viewModel.pokemonList.collectAsState(initial = emptyList())

    // Variables para saber que pantalla mostrar dentro de la pokedex
    var vista0 by rememberSaveable { mutableStateOf(false) }
    var vista1 by rememberSaveable { mutableStateOf(false) }
    var vista2 by rememberSaveable { mutableStateOf(false) }
    var vista3 by rememberSaveable { mutableStateOf(false) }

    ConstraintLayout(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Red)
            .padding(horizontal = 16.dp)
    ) {
        val (contentBox, pokeballImage, adminButton, logoutButton) = createRefs()

        // 1. BOTÓN CERRAR SESIÓN
        IconButton(
            onClick = onLogout,
            modifier = Modifier.constrainAs(logoutButton) {
                top.linkTo(parent.top, margin = 8.dp)
                end.linkTo(parent.end)
            }
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                contentDescription = "Logout",
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
        }

        // 2. CONTENEDOR PRINCIPAL
        Column(
            modifier = Modifier
                .constrainAs(contentBox) {
                    top.linkTo(logoutButton.bottom, margin = 8.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    bottom.linkTo(pokeballImage.top, margin = 16.dp)
                    width = Dimension.fillToConstraints
                    height = Dimension.fillToConstraints
                }
                .background(if (!vista0) Color.Black else Color.Cyan),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (vista0) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        "Lista",
                        modifier = Modifier.clickable { vista1 = true; vista2 = false; vista3 = false },
                        textDecoration = if (vista1) TextDecoration.Underline else TextDecoration.None,
                        fontWeight = FontWeight.Bold, color = Color.Black
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        "Cuadros",
                        modifier = Modifier.clickable { vista1 = false; vista2 = true; vista3 = false },
                        textDecoration = if (vista2) TextDecoration.Underline else TextDecoration.None,
                        fontWeight = FontWeight.Bold, color = Color.Black
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        "Tipos",
                        modifier = Modifier.clickable { vista1 = false; vista2 = false; vista3 = true },
                        textDecoration = if (vista3) TextDecoration.Underline else TextDecoration.None,
                        fontWeight = FontWeight.Bold, color = Color.Black
                    )
                }

                // Pasamos la lista de la base de datos a las subvistas
                Box(modifier = Modifier.fillMaxSize().padding(top = 8.dp)) {
                    if (vista1) {
                        ListaView(pokemons = pokemonsFromDb)
                    } else if (vista2) {
                        CuadriculaView(pokemons = pokemonsFromDb)
                    } else if (vista3) {
                        FiltradoView(pokemons = pokemonsFromDb)
                    }
                }
            }
        }

        // 3. BOTÓN POKÉBALL
        Image(
            painter = painterResource(id = R.drawable.pokeball),
            contentDescription = "Pokeball_Button",
            modifier = Modifier
                .size(130.dp)
                .constrainAs(pokeballImage) {
                    bottom.linkTo(parent.bottom, margin = 16.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
                .clickable {
                    vista0 = !vista0
                    if (vista0) { vista1 = true; vista2 = false; vista3 = false }
                }
        )

        // 4. BOTÓN ADMIN
        Button(
            onClick = {
                if (role == "ADMIN") onNavigateToAdmin()
                else Toast.makeText(context, "Solo para administradores", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.constrainAs(adminButton) {
                bottom.linkTo(parent.bottom, margin = 24.dp)
                end.linkTo(parent.end)
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black.copy(alpha = 0.6f)),
            shape = CircleShape,
            contentPadding = PaddingValues(8.dp)
        ) {
            Text("ADMIN", fontSize = 11.sp, color = Color.White)
        }
    }
}