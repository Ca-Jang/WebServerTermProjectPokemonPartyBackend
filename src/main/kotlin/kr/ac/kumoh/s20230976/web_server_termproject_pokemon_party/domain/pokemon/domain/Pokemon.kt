package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemon.domain

import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.IdClass
import jakarta.persistence.Table
import java.io.Serializable


data class PokemonId(
    var id: Int = 0,
    var formId: Int = 0
) : Serializable

@Entity
@Table(name = "pokemon")
@IdClass(PokemonId::class)
class Pokemon(
    @field:Id
    var id: Int,

    @field:Id
    var formId: Int,

    var name: String,
    var nameKo: String,
    var imageUrl: String,

    var typeId1: Int,
    var typeId2: Int? = null,

    var hp: Int? = null,
    var attack: Int? = null,
    var defence: Int? = null,
    var spAttack: Int? = null,
    var spDefence: Int? = null,
    var speed: Int? = null
)