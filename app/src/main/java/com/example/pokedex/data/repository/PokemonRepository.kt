package com.example.pokedex.data.repository

import com.example.pokedex.data.local.dao.PokemonDao
import com.example.pokedex.data.local.entities.PokemonEntity
import com.example.pokedex.data.local.entities.UserEntity
import com.example.pokedex.getPokemon
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PokemonRepository @Inject constructor(
    private val pokemonDao: PokemonDao
) {
    // --- Lógica de Usuarios (Login) ---
    suspend fun login(email: String, pass: String): UserEntity? {
        return pokemonDao.login(email, pass)
    }

    // --- Lógica de Pokémon ---
    fun getAllPokemons(): Flow<List<PokemonEntity>> = pokemonDao.getAllPokemons()

    suspend fun updatePokemon(pokemon: PokemonEntity) {
        pokemonDao.updatePokemon(pokemon)
    }

    suspend fun checkAndPopulateDatabase() {
        // 1. Comprobamos si ya hay pokemons para no duplicar cada vez que se abra
        val currentPokemons = pokemonDao.getAllPokemonsOnce() // Necesitarás este metodo en el DAO

        if (currentPokemons.isEmpty()) {
            // 2. Insertamos Usuarios de prueba
            pokemonDao.insertUser(UserEntity("admin@poke.com", "admin123", "ADMIN"))
            pokemonDao.insertUser(UserEntity("user@poke.com", "user123", "USER"))

            // 3. Convertimos tu lista getPokemon() a entidades de Room
            val initialList = getPokemon().map { pokemon ->
                PokemonEntity(
                    nombre = pokemon.nombre,
                    tipo = pokemon.tipo,
                    descripcion = pokemon.descripcion,
                    sprite = pokemon.sprite
                )
            }
            pokemonDao.insertAllPokemons(initialList)
        }
    }
}