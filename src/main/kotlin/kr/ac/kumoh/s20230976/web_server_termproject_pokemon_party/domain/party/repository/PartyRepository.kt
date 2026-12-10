package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.repository

import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.domain.Party
import java.util.UUID

interface PartyRepository {
    fun save(party: Party): Party
    fun findByIdAndUserId(id: UUID, userId: UUID): Party?
    fun findAllByUserId(userId: UUID): List<Party>
    fun deleteByIDAndUserId(id: UUID, userId: UUID): Boolean
}