package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.domain

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.IdClass
import jakarta.persistence.Table
import java.io.Serializable
import java.util.UUID

data class PartyMemberId(
    var partyId: UUID = UUID(0L, 0L),
    var slot: Int = 0
) : Serializable

@Entity
@Table(name = "party_member")
@IdClass(PartyMemberId::class)
class PartyMember(
    @field:Id
    var partyId: UUID,
    @field:Id
    var slot: Int,
    var pokemonId: Int,
    var formId: Int,
    var itemId: Int
)