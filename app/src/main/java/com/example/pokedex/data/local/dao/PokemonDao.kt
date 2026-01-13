package com.example.pokedex.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.pokedex.data.local.entities.PokemonEntity
import com.example.pokedex.data.local.entities.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PokemonDao {
    // LOGIN: Busca un usuario que coincida con email y password
    @Query("SELECT * FROM users WHERE email = :email AND password = :password")
    suspend fun login(email: String, password: String): UserEntity?

    // POKÉMON: Obtener todos (usamos Flow para que la UI se actualice sola)
    @Query("SELECT * FROM pokemons")
    fun getAllPokemons(): Flow<List<PokemonEntity>>

    // EDICIÓN: El Admin usará esto para guardar cambios
    @Update
    suspend fun updatePokemon(pokemon: PokemonEntity)

    // INICIALIZACIÓN: Para meter los datos la primera vez
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllPokemons(list: List<PokemonEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertUser(user: UserEntity)

    @Query("SELECT * FROM pokemons LIMIT 1")
    suspend fun getAllPokemonsOnce(): List<PokemonEntity>
}