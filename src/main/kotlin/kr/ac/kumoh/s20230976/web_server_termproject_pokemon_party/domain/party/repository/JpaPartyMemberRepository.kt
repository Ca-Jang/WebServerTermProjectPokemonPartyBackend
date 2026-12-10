package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.repository

import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.domain.PartyMember
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.domain.PartyMemberId
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

interface SpringDataPartyMemberRepository : JpaRepository<PartyMember, PartyMemberId>{
    fun findByPartyId(partyId: UUID): List<PartyMember>
    fun deleteByPartyIdAndSlot(partyId: UUID, slot: Int): Long
}

@Repository
class JpaPartyMemberRepository(
    private val partyMemberRepository: SpringDataPartyMemberRepository
): PartyMemberRepository {
    override fun save(partyMember: PartyMember): PartyMember =
        partyMemberRepository.save(partyMember)

    override fun findByPartyId(partyId: UUID): List<PartyMember> =
        partyMemberRepository.findByPartyId(partyId)

    override fun deleteByPartyIdAndSlot(partyId: UUID, slot: Int): Boolean =
        partyMemberRepository.deleteByPartyIdAndSlot(partyId, slot) > 0
}