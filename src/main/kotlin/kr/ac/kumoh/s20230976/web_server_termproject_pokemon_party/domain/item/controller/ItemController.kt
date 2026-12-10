package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.dto.CreateItemRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.dto.ItemResponse
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.dto.UpdateItemRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.service.ItemService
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

@Tag(name = "Item", description = "도구 관리 API")
@RestController
@RequestMapping("/api/v1/item")
class ItemController(
    private val itemService: ItemService
) {
    @Operation(summary = "도구 생성")
    @PostMapping
    fun createItem(
        @Valid @RequestBody createItemRequest: CreateItemRequest
    ): ResponseEntity<ItemResponse> =
        ResponseEntity.status(HttpStatus.CREATED).body(itemService.createItem(createItemRequest))

    @Operation(summary = "도구 조회")
    @GetMapping("/{id}")
    fun getItem(
        @PathVariable id: Int
    ): ResponseEntity<ItemResponse> =
        ResponseEntity.ok(itemService.getItemById(id))

    @Operation(summary = "도구 전체 조회")
    @GetMapping
    fun getAllItme(): ResponseEntity<List<ItemResponse>> =
        ResponseEntity.ok(itemService.getAllItem())

    @Operation(summary = "도구 수정")
    @PutMapping("/{id}")
    fun updateItem(
        @PathVariable id: Int,
        @Valid @RequestBody updateItemRequest: UpdateItemRequest
    ): ResponseEntity<ItemResponse> =
        ResponseEntity.ok(itemService.updateItem(id, updateItemRequest))

    @Operation(summary = "도구 삭제")
    @DeleteMapping("/{id}")
    fun deleteItem(@PathVariable id: Int){
        itemService.deleteItem(id)
    }
}