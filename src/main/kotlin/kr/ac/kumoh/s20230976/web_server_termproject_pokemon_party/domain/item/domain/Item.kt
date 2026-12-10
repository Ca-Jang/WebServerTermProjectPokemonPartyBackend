package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.item.domain

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "item")
class Item (
    @field:Id
    var id: Int,
    var name: String,
    var describe: String,
    var imageUrl: String
)