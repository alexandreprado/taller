package com.ducatti.rickandmortydemo.data.local

import android.content.Context
import androidx.room.Room

object CharacterProvider {
    @Volatile
    private var db: AppDb? = null

    fun get(context: Context): AppDb =
        db ?: synchronized(this) {
            db ?: Room.databaseBuilder(
                context.applicationContext,
                klass = AppDb::class.java,
                name = "rnm.db"
            ).fallbackToDestructiveMigration().build().also { db = it }
        }
}
