package kr.ac.kumoh.s20230976.web_server_termproject_pokemon_party.domain.party.domain

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.OffsetDateTime
import java.util.UUID

@Entity
@Table(name = "party")
class Party (
    @field:Id
    var id: UUID = UUID.randomUUID(),
    var userId: UUID,
    var name: String,
    var createdAt: OffsetDateTime = OffsetDateTime.now(),

)