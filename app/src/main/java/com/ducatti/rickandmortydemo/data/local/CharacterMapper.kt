package com.ducatti.rickandmortydemo.data.local

import com.ducatti.rickandmortydemo.data.model.Character

fun Character.toEntity(page: Int) = CharacterEntity(
    id = id,
    name = name,
    status = status,
    species = species,
    image = image,
    page = page
)

fun CharacterEntity.toModel() = Character(
    id = id,
    name = name,
    status = status,
    species = species,
    image = image
)
