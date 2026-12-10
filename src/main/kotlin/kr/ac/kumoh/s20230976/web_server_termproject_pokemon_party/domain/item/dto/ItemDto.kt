package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.domain.Item

data class CreateItemRequest(
    @field:Min(1)
    @field:Schema(description = "PokeAPI를 기준으로 한 도구 아이디", example = "264")
    val id: Int,
    @field:NotBlank(message = "도구 이름은 필수입니다.")
    @field:Schema(description = "도구 이름", example = "구애스카프")
    val name: String,
    @field:Schema(description = "도구 설명",
        example = "기술을 구애받는 스카프. 지니게 하면 스피드는 올라가지만 같은 기술밖에 쓸 수 없다.")
    val describe: String,
    @field:Schema(description = "도구 이미지 URL",
        example = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/items/choice-scarf.png")
    val imageURL: String
){
    fun toEntity(): Item =
        Item(
            id = id,
            name = name,
            describe = describe,
            imageUrl = imageURL
        )
}

data class UpdateItemRequest(
    @field:NotBlank(message = "도구 이름은 필수입니다.")
    @field:Schema(description = "도구 이름", example = "구애스카프")
    val name: String,
    @field:Schema(description = "도구 설명",
        example = "기술을 구애받는 스카프. 지니게 하면 스피드는 올라가지만 같은 기술밖에 쓸 수 없다.")
    val describe: String,
    @field:Schema(description = "도구 이미지 URL",
        example = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/items/choice-scarf.png")
    val imageURL: String
)

data class ItemResponse(
    @field:Schema(description = "PokeAPI를 기준으로 한 도구 아이디", example = "264")
    val id: Int,
    @field:Schema(description = "도구 이름", example = "구애스카프")
    val name: String,
    @field:Schema(description = "도구 설명",
        example = "기술을 구애받는 스카프. 지니게 하면 스피드는 올라가지만 같은 기술밖에 쓸 수 없다.")
    val describe: String,
    @field:Schema(description = "도구 이미지 URL",
        example = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/items/choice-scarf.png")
    val imageURL: String
){
    companion object{
        fun from(item: Item): ItemResponse =
            ItemResponse(
                id = item.id,
                name = item.name,
                describe = item.describe,
                imageURL = item.imageUrl
            )
    }
}