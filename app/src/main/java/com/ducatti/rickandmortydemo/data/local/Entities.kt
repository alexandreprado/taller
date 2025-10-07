package com.ducatti.rickandmortydemo.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "characters")
data class CharacterEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val image: String,
    val page: Int
)

@Entity(tableName = "meta")
data class MetaEntity(
    @PrimaryKey val key: String = "characters",
    val nextUrl: String?,
    val lastUpdated: Long
)
