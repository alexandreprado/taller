package com.ducatti.rickandmortydemo.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface CharactersDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<CharacterEntity>)

    @Query("SELECT * FROM characters ORDER BY id ASC")
    suspend fun all(): List<CharacterEntity>

    @Query("SELECT * FROM characters WHERE page = :page ORDER BY id ASC")
    suspend fun byPage(page: Int): List<CharacterEntity>

    @Query("DELETE FROM characters")
    suspend fun clear()
}

@Dao
interface MetaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(meta: MetaEntity)

    @Query("SELECT * FROM meta WHERE `key` = 'characters' LIMIT 1")
    suspend fun get(): MetaEntity?
}
