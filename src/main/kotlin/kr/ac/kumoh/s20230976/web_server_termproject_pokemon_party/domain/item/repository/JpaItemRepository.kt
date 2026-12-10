package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.repository

import kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.domain.Item
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

interface SpringDataItemRepository : JpaRepository<Item, Int>{
}

@Repository
class JpaItemRepository(
    private val jpaItemRepository: SpringDataItemRepository
): ItemRepository {
    override fun save(item: Item): Item {
        val saved = jpaItemRepository.save(item)
        return saved
    }

    override fun findAll(): List<Item> =
        jpaItemRepository.findAll()

    override fun findById(id: Int): Item? =
        jpaItemRepository.findById(id).orElse(null)

    override fun deleteById(id: Int): Boolean {
        if(!jpaItemRepository.existsById(id)) return false
        jpaItemRepository.deleteById(id)
        return true
    }
}