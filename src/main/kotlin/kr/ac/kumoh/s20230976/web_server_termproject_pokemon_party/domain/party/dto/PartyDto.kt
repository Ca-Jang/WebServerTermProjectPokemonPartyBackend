package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.dto.ItemResponse
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.domain.Party
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.domain.PartyMember
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.dto.PokemonResponse
import java.time.OffsetDateTime
import java.util.*

data class PartyMemberRequest(
//    @field:Min(1)
//    @field:Schema(description = "파티 슬롯", example = "1")
//    val slot: Int,

    @field:Min(1)
    @field:Schema(description = "포켓몬 전국 도감 번호", example = "778")
    val pokemonId: Int,

    @field:Min(1)
    @field:Schema(description = "PokeAPI 기준 폼 번호", example = "1213")
    val formId: Int,

    @field:Min(1)
    @field:Schema(description = "PokeAPI 기준 도구 번호", example = "264")
    val itemId: Int
){
    fun toEntity(partyId: UUID, slot: Int): PartyMember =
        PartyMember(
            partyId = partyId,
            slot = slot,
            pokemonId = pokemonId,
            formId = formId,
            itemId = itemId
        )
}

data class CreatePartyRequest(
    @field:NotBlank(message = "파티 이름은 필수입니다.")
    @field:Schema(description = "파티 이름", example = "내 파티")
    val name: String,

    @field:Size(max = 6)
    val partyMember: List<PartyMemberRequest>
){
    fun toEntity(userId: UUID): Party =
        Party(
            userId = userId,
            name = name,
        )
}

data class UpdatePartyRequest(
    @field:NotBlank(message = "partyId는 필수입니다.")
    val partyId: UUID,

    @field:NotBlank(message = "파티 이름은 필수입니다.")
    @field:Schema(description = "파티 이름", example = "내 파티")
    val name: String,

    @field:Size(max = 6)
    val partyMember: List<PartyMemberRequest>
)


data class PartyMemberResponse(
    @field:Schema(description = "파티 슬롯", example = "1")
    val slot: Int,
    val pokemonResponse: PokemonResponse,
    val itemResponse: ItemResponse
){
    companion object{
        fun from(
            partyMember: PartyMember,
            pokemonResponse: PokemonResponse,
            itemResponse: ItemResponse
            ): PartyMemberResponse =
            PartyMemberResponse(
                slot = partyMember.slot,
                pokemonResponse = pokemonResponse,
                itemResponse = itemResponse
            )
    }
}

data class PartyResponse(
    @field:Schema(description = "파티 UUID",
        example = "a57b1b2d-9d41-4e85-9eea-0a47aa87e274")
    val id: UUID,
    @field:Schema(description = "유저 UUID",
        example = "a57b1b2d-9d41-4e85-9eea-0a47aa87e274")
    val userId: UUID,
    @field:Schema(description = "파티 이름", example = "내 파티")
    val name: String,
    @field:Schema(description = "만들어진 시각", example = "2000-01-01T00:00:00.000")
    val createdAt: OffsetDateTime,
    val partyMember: List<PartyMemberResponse>
){
    companion object{
        fun from(party: Party, partyMember: List<PartyMemberResponse>): PartyResponse =
            PartyResponse(
                id = party.id,
                userId = party.userId,
                name = party.name,
                createdAt = party.createdAt,
                partyMember = partyMember
            )
    }
}