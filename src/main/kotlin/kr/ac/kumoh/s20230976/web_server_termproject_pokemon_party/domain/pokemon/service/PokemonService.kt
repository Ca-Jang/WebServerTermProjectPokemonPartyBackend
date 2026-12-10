package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.service

import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.domain.PokemonId
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.dto.CreatePokemonRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.dto.PokemonResponse
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.dto.UpdatePokemonRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.repository.PokemonRepository
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.dto.TypeResponse
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.service.TypeService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class PokemonService(
    private val pokemonRepository: PokemonRepository,
    private val pokemonTypeService: TypeService
) {
    @Transactional
    fun createPokemon(createPokemonRequest: CreatePokemonRequest): PokemonResponse {
        val saved = pokemonRepository.save(createPokemonRequest.toEntity())

        return PokemonResponse.from(
            saved,
            pokemonTypeService.getType(saved.typeId1),
            getNullableType(saved.typeId2)
        )
    }

    fun getPokemon(pokemonId: PokemonId): PokemonResponse {
        val pokemon = pokemonRepository.findById(pokemonId)
            ?: throw NoSuchElementException("포켓몬을 찾을수 없습니다. $pokemonId")
        return PokemonResponse.from(
            pokemon,
            pokemonTypeService.getType(pokemon.typeId1),
            getNullableType(pokemon.typeId2)
        )
    }

    fun getAllPokemon(): List<PokemonResponse> =
        pokemonRepository.findAll().map {
            PokemonResponse.from(
                it,
                pokemonTypeService.getType(it.typeId1),
                getNullableType(it.typeId2)
            )
        }

    @Transactional
    fun updatePokemon(
        pokemonId: PokemonId,
        updatePokemonRequest: UpdatePokemonRequest
    ): PokemonResponse {
        val existing = pokemonRepository.findById(pokemonId)
            ?: throw NoSuchElementException("포켓몬을 찾을수 없습니다. $pokemonId")

        existing.name = updatePokemonRequest.name
        existing.nameKo = updatePokemonRequest.nameKo
        existing.imageUrl = updatePokemonRequest.imageUrl

        existing.typeId1 = updatePokemonRequest.typeId1
        existing.typeId2 = updatePokemonRequest.typeId2

        existing.hp = updatePokemonRequest.hp
        existing.attack = updatePokemonRequest.attack
        existing.defence = updatePokemonRequest.defence
        existing.spAttack = updatePokemonRequest.spAttack
        existing.spDefence = updatePokemonRequest.spDefence
        existing.speed = updatePokemonRequest.speed

        return PokemonResponse.from(
            existing,
            pokemonTypeService.getType(existing.typeId1),
            getNullableType(existing.typeId2)
        )
    }

    @Transactional
    fun deletePokemon(pokemonId: PokemonId) {
        if(!pokemonRepository.deleteById(pokemonId)){
            throw NoSuchElementException("포켓몬을 찾을수 없습니다. $pokemonId")
        }
    }


    private fun getNullableType(typeId: Int?): TypeResponse? {
        return if (typeId != null) {
            pokemonTypeService.getType(typeId)
        } else {
            null
        }
    }
}

