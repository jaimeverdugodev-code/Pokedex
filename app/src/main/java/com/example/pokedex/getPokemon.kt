package com.example.pokedex

import com.example.pokedex.model.Pokemons

// Función que devuelve una lista de objetos Pokémon con sus datos
fun getPokemon():List<Pokemons>{
    return listOf(
        Pokemons(
            "Bulbasaur",
            "Planta",
            "Un Pokémon que nace con una semilla en la espalda que crece con él.",
            R.drawable.bulbasaur
        ),
        Pokemons(
            "Charmander",
            "Fuego",
            "Prefiere las cosas calientes. Dicen que cuando llueve sale vapor de la punta de su cola.",
            R.drawable.charmander
        ),
        Pokemons(
            "Squirtle",
            "Agua",
            "Su caparazón no solo lo protege, también reduce la resistencia al nadar.",
            R.drawable.squirtle
        ),
        Pokemons(
            "Pikachu",
            "Eléctrico",
            "Almacena electricidad en sus mejillas. Si se enfada, suelta chispas.",
            R.drawable.pikachu
        ),
        Pokemons(
            "Jigglypuff",
            "Hada",
            "Canta melodías que adormecen a cualquiera que las escuche.",
            R.drawable.jigglypuff
        ),
        Pokemons(
            "Meowth",
            "Normal",
            "Le encanta el dinero brillante y puede caminar en dos patas.",
            R.drawable.meowth
        ),
        Pokemons(
            "Psyduck",
            "Agua",
            "Sufre de dolores de cabeza que liberan poder psíquico.",
            R.drawable.psyduck
        ),
        Pokemons(
            "Machop",
            "Lucha",
            "Entrena constantemente para dominar cualquier tipo de combate.",
            R.drawable.machop
        ),
        Pokemons(
            "Geodude",
            "Roca",
            "Suele encontrarse en caminos de montaña. Parece una simple roca.",
            R.drawable.geodude
        ),
        Pokemons(
            "Gastly",
            "Fantasma",
            "Su cuerpo gaseoso puede rodear a su enemigo y asfixiarlo.",
            R.drawable.gastly
        ),
        Pokemons(
            "Eevee",
            "Normal",
            "Tiene una estructura genética inestable que le permite evolucionar de muchas formas.",
            R.drawable.eevee
        ),
        Pokemons(
            "Vulpix",
            "Fuego",
            "Cuando nace, tiene una sola cola que se divide conforme crece.",
            R.drawable.vulpix
        ),
        Pokemons(
            "Growlithe",
            "Fuego",
            "Es muy fiel y valiente, protege a su entrenador con ferocidad.",
            R.drawable.growlithe
        ),
        Pokemons(
            "Poliwag",
            "Agua",
            "Su piel es tan fina que se pueden ver sus órganos internos.",
            R.drawable.poliwag
        ),
        Pokemons(
            "Abra",
            "Psíquico",
            "Duerme 18 horas al día, pero se teletransporta si siente peligro.",
            R.drawable.abra
        ),
        Pokemons(
            "Magnemite",
            "Eléctrico",
            "Flota gracias al magnetismo y absorbe electricidad del ambiente.",
            R.drawable.magnemite
        ),
        Pokemons(
            "Onix",
            "Roca",
            "Su cuerpo de roca se endurece con los años hasta volverse diamantino.",
            R.drawable.onix
        ),
        Pokemons(
            "Cubone",
            "Tierra",
            "Lleva el cráneo de su madre como casco y llora por las noches.",
            R.drawable.cubone
        ),
        Pokemons(
            "Hitmonlee",
            "Lucha",
            "Sus piernas pueden estirarse para atacar a distancia con potentes patadas.",
            R.drawable.hitmonlee
        ),
        Pokemons(
            "Lapras",
            "Agua",
            "Es inteligente y amable, transporta a la gente a través de mares y lagos.",
            R.drawable.lapras
        )

    )
}