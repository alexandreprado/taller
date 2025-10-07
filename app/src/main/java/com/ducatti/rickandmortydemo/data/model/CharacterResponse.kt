package com.ducatti.rickandmortydemo.data.model

import kotlinx.serialization.Serializable

@Serializable
data class CharactersResponse(
    val info: CharacterInfo,
    val results: List<Character>
)
