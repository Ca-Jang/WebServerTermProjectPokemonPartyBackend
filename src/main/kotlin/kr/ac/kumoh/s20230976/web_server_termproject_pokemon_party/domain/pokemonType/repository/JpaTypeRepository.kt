package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.repository

import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.domain.PokemonType
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

interface SpringDataTypeRepository: JpaRepository<PokemonType, Int> {
}

@Repository
class JpaTypeRepository (
    private val jpaTypeRepository: SpringDataTypeRepository
): TypeRepository{
    override fun save(pokemonType: PokemonType): PokemonType =
        jpaTypeRepository.save(pokemonType)

    override fun findAll(): List<PokemonType> =
        jpaTypeRepository.findAll()

    override fun findById(id: Int): PokemonType? =
        jpaTypeRepository.findById(id).orElse(null)

    override fun deleteById(id: Int): Boolean {
        if (!jpaTypeRepository.existsById(id)) return false
        jpaTypeRepository.deleteById(id)
        return true
    }
}