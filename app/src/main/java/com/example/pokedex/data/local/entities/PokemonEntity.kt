package com.example.pokedex.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

// PokemonEntity.kt
@Entity(tableName = "pokemons")
data class PokemonEntity(
    @PrimaryKey val nombre: String,
    val tipo: String,
    val descripcion: String,
    val sprite: Int
)