package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.service

import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.dto.CreateItemRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.dto.ItemResponse
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.dto.UpdateItemRequest
import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.repository.ItemRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class ItemService(
    val itemRepository: ItemRepository
) {
    @Transactional
    fun createItem(createItemRequest: CreateItemRequest): ItemResponse {
        val saved = itemRepository.save(createItemRequest.toEntity())
        return ItemResponse.from(saved)
        }

    fun getItemById(id: Int): ItemResponse {
        val item = itemRepository.findById(id)
            ?: throw NoSuchElementException("해당 아이템이 존재하지 않습니다. $id")
        return ItemResponse.from(item)
    }

    fun getAllItem(): List<ItemResponse> {
        val items = itemRepository.findAll()
        return items.map (ItemResponse::from)
    }

    @Transactional
    fun updateItem(id: Int, updateItemRequest: UpdateItemRequest): ItemResponse {
        val existing = itemRepository.findById(id)
            ?: throw NoSuchElementException("해당 아이템이 존재하지 않습니다. $id")

        existing.name = updateItemRequest.name
        existing.describe = updateItemRequest.describe
        existing.imageUrl = updateItemRequest.imageURL
        return ItemResponse.from(existing)
    }

    @Transactional
    fun deleteItem(id: Int) {
        if(!itemRepository.deleteById(id)){
            throw NoSuchElementException("해당 아이템이 존재하지 않습니다. $id")
        }
    }
}