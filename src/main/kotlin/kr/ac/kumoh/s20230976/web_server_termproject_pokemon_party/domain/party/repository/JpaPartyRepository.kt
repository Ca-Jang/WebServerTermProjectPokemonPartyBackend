package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.repository

import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.domain.Party
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

interface SpringDataPartyRepository : JpaRepository<Party, UUID>{
    fun findByIdAndUserId(id: UUID, userId: UUID): Party?
    fun findAllByUserId(userId: UUID): List<Party>
    fun deleteByIdAndUserId(id: UUID, userId: UUID): Long
}

@Repository
class JpaPartyRepository(
    private val partyRepository: SpringDataPartyRepository
): PartyRepository {
    override fun save(party: Party): Party =
        partyRepository.save(party)

    override fun findByIdAndUserId(id: UUID,userId: UUID): Party? =
        partyRepository.findByIdAndUserId(id, userId)

    override fun findAllByUserId(userId: UUID): List<Party> =
        partyRepository.findAllByUserId(userId)

    override fun deleteByIDAndUserId(id: UUID, userId: UUID): Boolean =
        partyRepository.deleteByIdAndUserId(id, userId) > 0
}