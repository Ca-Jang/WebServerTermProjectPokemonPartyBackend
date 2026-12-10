package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.repository

import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.domain.PokemonType

interface TypeRepository {
    fun save(pokemonType: PokemonType): PokemonType
    fun findAll(): List<PokemonType>
    fun findById(id: Int): PokemonType?
    fun deleteById(id: Int): Boolean
}