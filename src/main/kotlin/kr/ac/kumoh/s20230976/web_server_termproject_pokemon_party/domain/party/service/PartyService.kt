package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.service

import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.service.ItemService
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.domain.PartyMember
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.dto.CreatePartyRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.dto.PartyMemberResponse
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.dto.PartyResponse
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
            ?: throw NoSuchElementException("등록된 파티가 없습니다.")
        val partyMember = partyMemberRepository.findByPartyId(party.id)
        val partyMemberResponse: MutableList<PartyMemberResponse> = mutableListOf()

        for (member in partyMember) {
            partyMemberResponse.add(toPartyMemberResponse(member))
        }
        return PartyResponse.from(
            party = party,
            partyMember = partyMemberResponse,
        )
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