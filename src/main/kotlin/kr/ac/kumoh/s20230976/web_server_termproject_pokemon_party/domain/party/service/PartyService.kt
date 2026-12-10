package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.service

import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.service.ItemService
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.domain.PartyMember
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.dto.CreatePartyRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.dto.PartyMemberResponse
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.dto.PartyResponse
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.dto.UpdatePartyRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.repository.PartyMemberRepository
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.repository.PartyRepository
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.domain.PokemonId
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.service.PokemonService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Service
@Transactional(readOnly = true)
class PartyService(
    private val partyRepository: PartyRepository,
    private val partyMemberRepository: PartyMemberRepository,
    private val pokemonService: PokemonService,
    private val itemService: ItemService,
) {
    @Transactional
    fun createParty(userId: UUID,createPartyRequest: CreatePartyRequest): PartyResponse {
        val savedParty = partyRepository.save(createPartyRequest.toEntity(userId))

//      파티 멤버 하나하나 저장후
//      List<PartyMemberResponse>에 넣기
        val partyMemberRequest = createPartyRequest.partyMember
        val partyMemberResponse: MutableList<PartyMemberResponse> = mutableListOf()
        for ((index, memberRequest) in partyMemberRequest.withIndex()){
            // partyMemberRepository로 저장
            val slot = index + 1
            val savedMember = partyMemberRepository.save(
                memberRequest.toEntity(partyId = savedParty.id,slot = slot)
            )

            // List<PartyMemberResponse>에 삽입
            partyMemberResponse.add(toPartyMemberResponse((savedMember)))
        }

        return PartyResponse.from(
            party = savedParty,
            partyMember = partyMemberResponse,
        )
    }

    fun getParty(userId: UUID, partyId: UUID): PartyResponse{
        val party = partyRepository.findByIdAndUserId(partyId,userId)
            ?: throw NoSuchElementException("등록된 파티가 없습니다. $partyId")
        val partyMember = partyMemberRepository.findAllByPartyId(party.id)
        val partyMemberResponse: MutableList<PartyMemberResponse> = mutableListOf()

        for (member in partyMember) {
            partyMemberResponse.add(toPartyMemberResponse(member))
        }
        return PartyResponse.from(
            party = party,
            partyMember = partyMemberResponse,
        )
    }

    fun getAllParty(userId: UUID): List<PartyResponse> {
        var partyResponse: MutableList<PartyResponse> = mutableListOf()
        val parties = partyRepository.findAllByUserId(userId)
        // 파티 List 순회
        for (party in parties) {
            // 멤버 별로 순회
            val partyMember = partyMemberRepository.findAllByPartyId(party.id)
            val partyMemberResponse: MutableList<PartyMemberResponse> = mutableListOf()
            for(member in partyMember){
                partyMemberResponse.add(toPartyMemberResponse(member))
            }

            // PartyResponse로 조립
            partyResponse.add(
                PartyResponse.from(
                    party = party,
                    partyMember = partyMemberResponse,
                )
            )
        }
        return partyResponse
    }

    @Transactional
    fun updateParty(userId: UUID, updatePartyRequest: UpdatePartyRequest): PartyResponse{
        val exist = partyRepository.findByIdAndUserId(updatePartyRequest.partyId, userId)
            ?: throw NoSuchElementException("등록된 파티가 없습니다. ${updatePartyRequest.partyId}")

        exist.name = updatePartyRequest.name

        // 파티를 비우고 처음부터 새로 채우기
        partyMemberRepository.deleteAllByPartyId(exist.id)
        partyMemberRepository.flush()

        val partyMemberResponse: MutableList<PartyMemberResponse> = mutableListOf()
        // update request 정보로 저장
        for((index, memberRequest) in updatePartyRequest.partyMember.withIndex()){
            val slot = index + 1
            val savedMember = partyMemberRepository.save(
                memberRequest.toEntity(partyId = exist.id, slot = slot)
            )

            partyMemberResponse.add(
                toPartyMemberResponse(savedMember)
            )
        }

        return PartyResponse.from(exist, partyMemberResponse)
    }

    @Transactional
    fun deleteParty(userId: UUID, partyId: UUID){
        if(!partyRepository.deleteByIdAndUserId(partyId, userId)) {
            throw NoSuchElementException("등록된 파티가 없습니다. $partyId")
        }

//        ON DELETE CASCADE 하면 안써도 됨
//        partyMemberRepository.deleteAllByPartyId(partyId)
    }


    private fun toPartyMemberResponse(member: PartyMember): PartyMemberResponse {
        val pokemonId = PokemonId(member.pokemonId, member.formId)
        val pokemonResponse = pokemonService.getPokemon(pokemonId)
        val itemResponse = itemService.getItemById(member.itemId)

        return PartyMemberResponse.from(
            partyMember = member,
            pokemonResponse = pokemonResponse,
            itemResponse = itemResponse
        )
    }
}