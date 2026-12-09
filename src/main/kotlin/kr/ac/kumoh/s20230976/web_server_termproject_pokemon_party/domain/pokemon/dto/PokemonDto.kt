package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.domain.Pokemon
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.dto.TypeResponse

@Schema(description = "포켓몬 생성 요청")
data class CreatePokemonRequest(
    @field:Min(1)
    @field:Schema(description = "포켓몬 전국도감 기준 번호", example = "778")
    val id: Int,

    @field:Min(1)
    @field:Schema(description = "pokeAPI 기준 번호", example = "1213")
    val formId: Int,

    @field:NotBlank(message = "name은 필수입니다.")
    val name: String,

    @field:NotBlank(message = "nameKo는 필수입니다.")
    val nameKo: String,

    @field:NotBlank(message = "imageUrl는 필수입니다.")
    val imageUrl: String,

    @field:Min(1)
    @field:Schema(description = "pokeAPI 기준 타입 번호", example = "8")
    val typeId1: Int,

    @field:Schema(description = "pokeAPI 기준 타입 번호", example = "18")
    val typeId2: Int? = null,

//    55 90 80 50 105 96
    @field:Schema(description = "체력 종족값", example = "55")
    val hp: Int? = null,
    @field:Schema(description = "공격 종족값", example = "90")
    val attack: Int? = null,
    @field:Schema(description = "방어 종족값", example = "80")
    val defence: Int? = null,
    @field:Schema(description = "특수 공격 종족값", example = "50")
    val spAttack: Int? = null,
    @field:Schema(description = "특수 방어 종족값", example = "105")
    val spDefence: Int? = null,
    @field:Schema(description = "스피드 종족값", example = "96")
    val speed: Int? = null
){
    fun toEntity(): Pokemon {
        return Pokemon(
            id = id,
            formId = formId,
            name = name,
            nameKo = nameKo,
            imageUrl = imageUrl,
            typeId1 = typeId1,
            typeId2 = typeId2,
            hp = hp,
            attack = attack,
            defence = defence,
            spAttack = spAttack,
            spDefence = spDefence,
            speed = speed,
        )
    }
}

@Schema(description = "포켓몬 수정 요청")
data class UpdatePokemonRequest(
    @field:NotBlank(message = "name은 필수입니다.")
    val name: String,

    @field:NotBlank(message = "nameKo는 필수입니다.")
    val nameKo: String,

    @field:NotBlank(message = "imageUrl는 필수입니다.")
    val imageUrl: String,

    @field:Min(1)
    @field:Schema(description = "pokeAPI 기준 타입 번호", example = "8")
    val typeId1: Int,

    @field:Schema(description = "pokeAPI 기준 타입 번호", example = "18")
    val typeId2: Int? = null,

//    55 90 80 50 105 96
    @field:Schema(description = "체력 종족값", example = "55")
    val hp: Int? = null,
    @field:Schema(description = "공격 종족값", example = "90")
    val attack: Int? = null,
    @field:Schema(description = "방어 종족값", example = "80")
    val defence: Int? = null,
    @field:Schema(description = "특수 공격 종족값", example = "50")
    val spAttack: Int? = null,
    @field:Schema(description = "특수 방어 종족값", example = "105")
    val spDefence: Int? = null,
    @field:Schema(description = "스피드 종족값", example = "96")
    val speed: Int? = null
)


data class PokemonResponse(
    @field:Schema(description = "포켓몬 전국 도감 번호", example = "778")
    val id: Int,
    @field:Schema(description = "pokeAPI 기준 폼 번호", example = "1213")
    val formId: Int,
    @field:Schema(description = "포켓몬 영문 이름", example = "mimikyu")
    val name: String,
    @field:Schema(description = "포켓몬 한글 이름", example = "따라큐")
    val nameKo: String,
    @field:Schema(description = "포켓몬 이미지 이름", example = "https://play.pokemonshowdown.com/sprites/dex/mimikyu.png")
    val imageUrl: String,

    @field:Schema(description = "pokeAPI 기준 타입 번호", example = "8")
    val typeId1: TypeResponse,
    @field:Schema(description = "pokeAPI 기준 타입 번호", example = "18")
    val typeId2: TypeResponse? = null,

    @field:Schema(description = "체력 종족값", example = "55")
    val hp: Int? = null,
    @field:Schema(description = "공격 종족값", example = "90")
    val attack: Int? = null,
    @field:Schema(description = "방어 종족값", example = "80")
    val defence: Int? = null,
    @field:Schema(description = "특수 공격 종족값", example = "50")
    val spAttack: Int? = null,
    @field:Schema(description = "특수 방어 종족값", example = "105")
    val spDefence: Int? = null,
    @field:Schema(description = "스피드 종족값", example = "96")
    val speed: Int? = null
){
    companion object{
        fun from(
            pokemon: Pokemon,
            typeId1: TypeResponse,
            typeId2: TypeResponse?,
        ): PokemonResponse =
            PokemonResponse(
                id = pokemon.id,
                formId = pokemon.formId,
                name = pokemon.name,
                nameKo = pokemon.nameKo,
                imageUrl = pokemon.imageUrl,
                typeId1 = typeId1,
                typeId2 = typeId2,
                hp = pokemon.hp,
                attack = pokemon.attack,
                defence = pokemon.defence,
                spAttack = pokemon.spAttack,
                spDefence = pokemon.spDefence,
                speed = pokemon.speed
            )
    }
}