package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.dto.CreateTypeRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.dto.TypeResponse
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.dto.UpdateTypeRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.service.TypeService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@Tag(name = "Pokemon Type", description = "포켓몬 타입 관리 API")
@RestController
@RequestMapping("/api/v1/type")
class TypeController (
    private val typeService: TypeService
){
    @Operation(summary = "타입 생성")
    @PostMapping
    fun createType(
        @Valid @RequestBody createTypeRequest: CreateTypeRequest
    ): ResponseEntity<TypeResponse> =
        ResponseEntity.status(HttpStatus.CREATED).body(typeService.createType(createTypeRequest))

    @Operation(summary = "타입 조회")
    @GetMapping("/{id}")
    fun getType(
        @PathVariable id: Int
    ): ResponseEntity<TypeResponse> =
        ResponseEntity.ok(typeService.getType(id))

    @Operation(summary = "타입 전체 조회")
    @GetMapping
    fun getAllType(): ResponseEntity<List<TypeResponse>> =
        ResponseEntity.ok(typeService.getAllType())

    @Operation(summary = "타입 정보 수정")
    @PutMapping("/{id}")
    fun updateType(
        @PathVariable id: Int,
        @Valid @RequestBody updateTypeRequest: UpdateTypeRequest
    ): ResponseEntity<TypeResponse> =
        ResponseEntity.ok(typeService.updateType(id, updateTypeRequest))

    @Operation(summary = "타입 삭제")
    @DeleteMapping("/{id}")
    fun deleteType(
        @PathVariable id: Int
    ){
        typeService.deleteType(id)
    }
}
