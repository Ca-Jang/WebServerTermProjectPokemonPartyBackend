package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.repository

import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.domain.Item

interface ItemRepository {
    fun save(item: Item): Item
    fun findAll(): List<Item>
    fun findById(id: Int): Item?
    fun deleteById(id: Int): Boolean
}