package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.repository

import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.domain.Pokemon
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.domain.PokemonId
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

interface SpringDataPokemonRepostory: JpaRepository<Pokemon, PokemonId>

@Repository
class JpaPokemonRepository(
    private val pokemonRepository: SpringDataPokemonRepostory
): PokemonRepository {
    override fun save(pokemon: Pokemon): Pokemon =
        pokemonRepository.save(pokemon)

    override fun findAll(): List<Pokemon> =
        pokemonRepository.findAll()

    override fun findById(pokemonId: PokemonId): Pokemon? =
        pokemonRepository.findById(pokemonId).orElse(null)

    override fun deleteById(pokemonId: PokemonId): Boolean {
        if(!pokemonRepository.existsById(pokemonId)) return false
        pokemonRepository.deleteById(pokemonId)
        return true
    }
}