package com.ducatti.rickandmortydemo.data.model

import kotlinx.serialization.Serializable

@Serializable
data class CharacterInfo(
    val count: Int,
    val pages: Int,
    val next: String? = null,
    val prev: String? = null
)
