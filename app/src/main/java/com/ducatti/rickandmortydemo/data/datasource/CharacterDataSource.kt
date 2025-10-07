package com.ducatti.rickandmortydemo.data.datasource

import com.ducatti.rickandmortydemo.data.api.CharacterApi
import com.ducatti.rickandmortydemo.data.model.CharactersResponse
import javax.inject.Inject

interface CharacterDataSource {
    suspend fun getCharacters(): CharactersResponse
    suspend fun getCharacters(url: String): CharactersResponse
}

class DefaultCharacterDataSource @Inject constructor(private val api: CharacterApi) :
    CharacterDataSource {

    override suspend fun getCharacters(): CharactersResponse {
        val response = api.getCharacters(1)
        return if (response.isSuccessful) {
            response.body() ?: throw Throwable("Empty response")
        } else {
            throw Throwable(response.message())
        }
    }

    override suspend fun getCharacters(url: String): CharactersResponse {
        val response = api.getCharactersFromURL(url)
        return if (response.isSuccessful) {
            response.body() ?: throw Throwable("Empty response")
        } else {
            throw Throwable(response.message())
        }
    }
}
