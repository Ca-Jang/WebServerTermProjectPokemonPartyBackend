package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.repository

import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.domain.PartyMember
import java.util.UUID

interface PartyMemberRepository {
    fun save(partyMember: PartyMember): PartyMember
    fun findByPartyId(partyId: UUID): List<PartyMember>
    fun deleteByPartyIdAndSlot(partyId: UUID, slot: Int): Boolean
}