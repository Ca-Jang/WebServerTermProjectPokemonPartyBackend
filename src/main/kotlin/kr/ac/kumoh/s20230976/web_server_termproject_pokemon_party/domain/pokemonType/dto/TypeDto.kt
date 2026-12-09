package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.domain.PokemonType

data class CreateTypeRequest(
    @field:Min(1)
    @field:Schema(description = "포켓몬 타입 id | id는 pokeAPI를 기준으로 사용", example = "1")
    val id: Int,

    @field:NotBlank(message = "typeName은 필수입니다.")
    @field:Schema(description = "포켓몬 타입 이름", example = "노말")
    val typeName: String,

    @field:Schema(description = "포켓몬 타입 아이콘 이미지 URL",
        example = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/types/generation-ix/champions/small/1.png")
    val imageUrl: String
){
    fun toEntity(): PokemonType = PokemonType(id, typeName, imageUrl)
}

data class UpdateTypeRequest(
    @field:NotBlank(message = "typeName은 필수입니다.")
    @field:Schema(description = "포켓몬 타입 이름", example = "노말")
    val typeName: String,

    @field:Schema(description = "포켓몬 타입 아이콘 이미지 URL",
        example = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/types/generation-ix/champions/small/1.png")
    val imageUrl: String
)

data class TypeResponse (
    @field:Schema(description = "포켓몬 타입 id | id는 pokeAPI를 기준으로 사용", example = "1")
    val id: Int,
    @field:Schema(description = "포켓몬 타입 이름", example = "노말")
    val typeName: String,
    @field:Schema(description = "포켓몬 타입 아이콘 이미지 URL",
        example = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/types/generation-ix/champions/small/1.png")
    val imageUrl: String
){
    companion object {
        fun from(pokemonType: PokemonType): TypeResponse =
            TypeResponse(
                id = pokemonType.id,
                typeName = pokemonType.typeName,
                imageUrl = pokemonType.imageUrl
            )
    }
}