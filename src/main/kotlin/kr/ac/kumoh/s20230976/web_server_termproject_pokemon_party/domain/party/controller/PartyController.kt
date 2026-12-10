package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.servlet.ServletRequest
import jakarta.validation.Valid
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.dto.CreatePartyRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.dto.PartyResponse
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.dto.UpdatePartyRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.service.PartyService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.web.bind.annotation.*
import java.util.*

@Tag(name = "Party", description = "파티 관리 API")
@RestController
@RequestMapping("/api/v1/party")
class PartyController(
    private val partyService: PartyService
) {
    @Operation(summary = "파티 생성")
    @PostMapping
    fun createParty(
        @AuthenticationPrincipal jwt: Jwt,
        @Valid @RequestBody createPartyRequest: CreatePartyRequest
    ): ResponseEntity<PartyResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.status(HttpStatus.CREATED).body(partyService.createParty(userId, createPartyRequest))
    }

    @Operation(summary = "파티 조회")
    @GetMapping("/{id}")
    fun getParty(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID
    ): ResponseEntity<PartyResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(partyService.getParty(userId,id))
    }

    @Operation(summary = "파티 전체 조회")
    @GetMapping
    fun getAllParty(
        @AuthenticationPrincipal jwt: Jwt, servletRequest: ServletRequest
    ): ResponseEntity<List<PartyResponse>>{
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(partyService.getAllParty(userId))
    }

    @Operation(summary = "파티 수정")
    @PutMapping("/{id}")
    fun updateParty(
        @PathVariable id: UUID,
        @Valid @RequestBody updatePartyRequest: UpdatePartyRequest,
        @AuthenticationPrincipal jwt: Jwt
    ): ResponseEntity<PartyResponse>{
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(partyService.updateParty(userId, id, updatePartyRequest))
    }

    @Operation(summary = "파티 삭제")
    @DeleteMapping("/{id}")
    fun deleteParty(
        @PathVariable id: UUID,
        @AuthenticationPrincipal jwt: Jwt
    ){
        val userId = UUID.fromString(jwt.subject)

        partyService.deleteParty(userId, id)
    }
}