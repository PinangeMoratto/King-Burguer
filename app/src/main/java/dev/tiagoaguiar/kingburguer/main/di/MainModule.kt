package dev.tiagoaguiar.kingburguer.main.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.tiagoaguiar.kingburguer.main.data.KingBurguerRepositoryImpl
import dev.tiagoaguiar.kingburguer.main.domain.KingBurguerRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class MainModule {

    @Binds
    @Singleton
    abstract fun providesRepository(repository: KingBurguerRepositoryImpl): KingBurguerRepository

}