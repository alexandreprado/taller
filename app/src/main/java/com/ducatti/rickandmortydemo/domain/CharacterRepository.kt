package com.ducatti.rickandmortydemo.domain

import android.content.Context
import com.ducatti.rickandmortydemo.data.datasource.CharacterDataSource
import com.ducatti.rickandmortydemo.data.local.CharacterProvider
import com.ducatti.rickandmortydemo.data.local.MetaEntity
import com.ducatti.rickandmortydemo.data.local.toEntity
import com.ducatti.rickandmortydemo.data.local.toModel
import com.ducatti.rickandmortydemo.data.model.Character
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import kotlin.math.max

interface CharacterRepository {
    suspend fun getCharacters(): Result<PageBundle>
    suspend fun getCharacters(nextUrl: String): Result<PageBundle>
}

data class PageBundle(
    val characters: List<Character>,
    val nextUrl: String?
)

class DefaultCharacterRepository @Inject constructor(
    private val dataSource: CharacterDataSource,
    @ApplicationContext context: Context
) :
    CharacterRepository {

    private val db by lazy { CharacterProvider.get(context) }
    private val timeout = 60 * 60 * 1000L // 1 hour

    override suspend fun getCharacters(): Result<PageBundle> = runCatching {

        val meta = db.meta().get()
        val cached = db.characters().byPage(page = 1)
        val now = System.currentTimeMillis()
        val isFresh = meta != null && now - meta.lastUpdated < timeout

        if (cached.isNotEmpty() && isFresh) {
            return@runCatching PageBundle(
                characters = cached.map { it.toModel() },
                nextUrl = meta?.nextUrl
            )
        }

        val resp = dataSource.getCharacters()
        val entities = resp.results.map { it.toEntity(page = 1) }
        if (cached.isEmpty()) {
            db.characters().upsertAll(entities)
        } else {
            db.characters().upsertAll(entities)
        }
        db.meta().upsert(MetaEntity(nextUrl = resp.info.next, lastUpdated = now))
        PageBundle(resp.results, resp.info.next)
    }

    override suspend fun getCharacters(nextUrl: String): Result<PageBundle> = runCatching {
        val page = nextUrl
            .substringAfter("page=", missingDelimiterValue = "2")
            .toIntOrNull()
            ?: max(
                2, db.characters().all()
                    .maxOfOrNull { it.page }?.plus(1) ?: 2
            )

        val cached = db.characters().byPage(page)
        val meta = db.meta().get()
        if (cached.isNotEmpty()) {
            return@runCatching PageBundle(
                characters = cached.map { it.toModel() },
                nextUrl = meta?.nextUrl
            )
        }

        val resp = dataSource.getCharacters(nextUrl)
        val entities = resp.results.map { it.toEntity(page) }
        db.characters().upsertAll(entities)
        db.meta().upsert(
            MetaEntity(
                nextUrl = resp.info.next,
                lastUpdated = System.currentTimeMillis()
            )
        )
        PageBundle(resp.results, resp.info.next)
    }
}
