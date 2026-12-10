package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.service

import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.dto.CreateTypeRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.dto.TypeResponse
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.dto.UpdateTypeRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.repository.TypeRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class TypeService(
    private val typeRepository: TypeRepository
) {
    @Transactional
    fun createType(createTypeRequest: CreateTypeRequest): TypeResponse {
        val saved = typeRepository.save(createTypeRequest.toEntity())
        return TypeResponse.from(saved)
    }

    fun getType(id: Int): TypeResponse {
        val type = typeRepository.findById(id)
            ?: throw NoSuchElementException("해당 id의 타입을 찾을 수 없습니다. $id")
        return TypeResponse.from(type)
    }

    fun getAllType(): List<TypeResponse> =
        typeRepository.findAll().map(TypeResponse::from)

    @Transactional
    fun updateType(
        id: Int,
        updateTypeRequest: UpdateTypeRequest
    ): TypeResponse {
        val existing = typeRepository.findById(id)
            ?: throw NoSuchElementException("해당 id의 타입을 찾을 수 없습니다. $id")

        existing.typeName = updateTypeRequest.typeName
        existing.imageUrl = updateTypeRequest.imageUrl

        return TypeResponse.from(existing)
    }

    @Transactional
    fun deleteType(id: Int) {
        if(!typeRepository.deleteById(id)) {
            throw NoSuchElementException("해당 id의 타입을 찾을 수 없습니다. $id")
        }
    }
}