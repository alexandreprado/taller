package com.ducatti.rickandmortydemo.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [CharacterEntity::class, MetaEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDb : RoomDatabase() {
    abstract fun characters(): CharactersDao
    abstract fun meta(): MetaDao
}
