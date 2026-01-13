package com.example.pokedex.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.pokedex.data.local.dao.PokemonDao
import com.example.pokedex.data.local.entities.PokemonEntity
import com.example.pokedex.data.local.entities.UserEntity

@Database(
    entities = [UserEntity::class, PokemonEntity::class],
    version = 1,
    exportSchema = false
)
abstract class PokemonDatabase : RoomDatabase() {
    abstract fun pokeDao(): PokemonDao
}