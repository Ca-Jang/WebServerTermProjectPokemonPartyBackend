package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.domain.Pokemon
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.domain.PokemonId
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.dto.CreatePokemonRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.dto.PokemonResponse
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.dto.UpdatePokemonRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.service.PokemonService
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

@Tag(name = "Pokemon", description = "포켓몬 관리 API")
@RestController
@RequestMapping("/api/v1/pokemon")
class PokemonController(
    private val pokemonService: PokemonService
) {
    @Operation(summary = "포켓몬 생성")
    @PostMapping
    fun createPokemon(
        @Valid @RequestBody createPokemonRequest: CreatePokemonRequest
    ): ResponseEntity<PokemonResponse> =
        ResponseEntity.status(HttpStatus.CREATED).body(pokemonService.createPokemon(createPokemonRequest))

    @Operation(summary = "포켓몬 조회")
    @GetMapping("/{id}/{formId}")
    fun getPokemon(
        @PathVariable id: Int,
        @PathVariable formId: Int
    ): ResponseEntity<PokemonResponse> {
        val pokemonId = PokemonId(id, formId)
        return ResponseEntity.ok(pokemonService.getPokemon(pokemonId))
    }

    @Operation(summary = "포켓몬 전체 조회")
    @GetMapping
    fun getAllPokemon(): ResponseEntity<List<PokemonResponse>> =
        ResponseEntity.ok(pokemonService.getAllPokemon())

    @Operation(summary = "포켓몬 정보 수정")
    @PutMapping("/{id}/{formId}")
    fun updatePokemon(
        @PathVariable id: Int,
        @PathVariable formId: Int,
        @Valid @RequestBody updatePokemonRequest: UpdatePokemonRequest
    ): ResponseEntity<PokemonResponse> {
        val pokemonId = PokemonId(id, formId)
        return ResponseEntity.ok(pokemonService.updatePokemon(pokemonId, updatePokemonRequest))
    }

    @Operation(summary = "포켓몬 삭제")
    @DeleteMapping("/{id}/{formId}")
    fun deletePokemon(
        @PathVariable id: Int,
        @PathVariable formId: Int
    ){
        val pokemonId = PokemonId(id, formId)
        pokemonService.deletePokemon(pokemonId)
    }
}