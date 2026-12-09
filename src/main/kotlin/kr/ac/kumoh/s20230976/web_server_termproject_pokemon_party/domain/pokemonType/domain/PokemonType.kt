package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.pokemonType.domain

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "type")
class PokemonType (
    @field:Id
    var id: Int,
    var typeName: String,
    var imageUrl: String
)