package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.repository

import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.domain.PartyMember
import java.util.*

interface PartyMemberRepository {
    fun save(partyMember: PartyMember): PartyMember
    fun findAllByPartyId(partyId: UUID): List<PartyMember>
    fun deleteByPartyIdAndSlot(partyId: UUID, slot: Int): Boolean
    fun deleteAllByPartyId(partyId: UUID)
    fun flush()
}