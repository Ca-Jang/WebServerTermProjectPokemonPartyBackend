package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.repository

import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.domain.Pokemon
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.domain.PokemonId

interface PokemonRepository {
    fun save(pokemon: Pokemon): Pokemon
    fun findAll(): List<Pokemon>
    fun findById(pokemonId: PokemonId): Pokemon?
    fun deleteById(pokemonId: PokemonId): Boolean
}