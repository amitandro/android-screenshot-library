package com.app.mobile.di

import com.app.mobile.data.repository.AuthRepositoryImpl
import com.app.mobile.data.repository.TaskRepositoryImpl
import com.app.mobile.domain.repository.AuthRepository
import com.app.mobile.domain.repository.TaskRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for binding repository implementations to interfaces
 * This enables dependency inversion - domain layer doesn't depend on data layer
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindTaskRepository(
        taskRepositoryImpl: TaskRepositoryImpl
    ): TaskRepository
}
