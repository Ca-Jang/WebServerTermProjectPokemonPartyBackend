package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.service

import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.service.ItemService
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.dto.CreatePartyRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.dto.PartyMemberResponse
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.dto.PartyResponse
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.repository.PartyMemberRepository
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.repository.PartyRepository
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.domain.PokemonId
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.service.PokemonService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
@Transactional(readOnly = true)
class PartyService(
    private val partyRepository: PartyRepository,
    private val partyMemberRepository: PartyMemberRepository,
    private val pokemonService: PokemonService,
    private val itemService: ItemService,
) {
    @Transactional
    fun createParty(
        userId: UUID,
        createPartyRequest: CreatePartyRequest
    ): PartyResponse {
        val savedParty = partyRepository.save(createPartyRequest.toEntity(userId))

//      파티 멤버 하나하나 저장후
//      List<PartyMemberResponse>에 넣기
        val partyMemberRequest = createPartyRequest.partyMember
        val partyMemberResponse: MutableList<PartyMemberResponse> = mutableListOf()
        for ((index, member) in partyMemberRequest.withIndex()){
            // partyMemberRepository로 저장
            val slot = index + 1
            val member = partyMemberRepository.save(member.toEntity(
                savedParty.userId,
                slot
            ))
            // List<PartyMemberResponse>에 삽입
            partyMemberResponse.add(PartyMemberResponse.from(
                partyMember = member,
                pokemonResponse = pokemonService.getPokemon(PokemonId(
                    member.pokemonId,
                    member.formId
                    )),
                itemResponse = itemService.getItemById(member.itemId)
            ))
        }

        return PartyResponse.from(
            party = savedParty,
            partyMember = partyMemberResponse,
        )
    }
}