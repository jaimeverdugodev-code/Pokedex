package com.example.pokedex.model

import androidx.annotation.DrawableRes

// Data class para representar un Pokémon con nombre, tipo, descripción e imagen
data class Pokemons(
    var nombre: String,
    var tipo: String,
    var descripcion: String,
    @DrawableRes var sprite: Int
)