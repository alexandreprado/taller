package com.ducatti.rickandmortydemo.data.api

import com.ducatti.rickandmortydemo.data.model.CharactersResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Url

interface CharacterApi {
    @GET("api/character")
    suspend fun getCharacters(@Query("page") page: Int): Response<CharactersResponse>

    @GET
    suspend fun getCharactersFromURL(@Url url: String): Response<CharactersResponse>
}
