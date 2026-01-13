package com.example.pokedex.ui.Pokedex

import androidx.lifecycle.ViewModel
import com.example.pokedex.data.repository.PokemonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class PokedexViewModel @Inject constructor(
    private val repository: PokemonRepository
) : ViewModel() {
    // Esto observa Room en tiempo real
    val pokemonList = repository.getAllPokemons()
}