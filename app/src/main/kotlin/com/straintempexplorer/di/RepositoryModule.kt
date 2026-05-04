package com.straintempexplorer.di

import com.straintempexplorer.data.repository.LogRepositoryImpl
import com.straintempexplorer.data.repository.StrainRepositoryImpl
import com.straintempexplorer.domain.repository.LogRepository
import com.straintempexplorer.domain.repository.StrainRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindStrainRepository(impl: StrainRepositoryImpl): StrainRepository

    @Binds
    @Singleton
    abstract fun bindLogRepository(impl: LogRepositoryImpl): LogRepository
}
