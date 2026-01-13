package com.example.pokedex.ui.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedex.data.local.entities.PokemonEntity
import com.example.pokedex.data.repository.PokemonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AdminViewModel @Inject constructor(
    private val repository: PokemonRepository
) : ViewModel() {

    // Lista de pokemons que viene de Room
    val pokemonList = repository.getAllPokemons()

    fun updatePokemon(pokemon: PokemonEntity) {
        viewModelScope.launch {
            repository.updatePokemon(pokemon)
        }
    }
}