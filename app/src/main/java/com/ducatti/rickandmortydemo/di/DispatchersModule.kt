package com.ducatti.rickandmortydemo.di

import com.ducatti.rickandmortydemo.data.ApplicationScope
import com.ducatti.rickandmortydemo.data.Dispatchers
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class DispatchersModule {
    @Provides
    internal fun dispatchers(): Dispatchers = Dispatchers.DispatchersInternal

    @Provides
    internal fun applicationScope(): ApplicationScope =
        Dispatchers.DispatchersInternal.applicationScope
}
