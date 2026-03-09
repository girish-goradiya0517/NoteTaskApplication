package com.example.notestaskapplication.di

import com.example.notestaskapplication.data.local.repo.NotesRepository
import com.example.notestaskapplication.domain.repository.NotesRepositoryImp
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun provideDatabaseRepository(
        repository: NotesRepositoryImp
    ): NotesRepository


}
