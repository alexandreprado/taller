package com.ducatti.rickandmortydemo.di

import com.ducatti.rickandmortydemo.data.datasource.CharacterDataSource
import com.ducatti.rickandmortydemo.data.datasource.DefaultCharacterDataSource
import com.ducatti.rickandmortydemo.domain.CharacterRepository
import com.ducatti.rickandmortydemo.domain.DefaultCharacterRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindCharacterRepository(impl: DefaultCharacterRepository): CharacterRepository

    @Binds
    @Singleton
    abstract fun bindCharacterDataSource(impl: DefaultCharacterDataSource): CharacterDataSource
}
