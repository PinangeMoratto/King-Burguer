package dev.tiagoaguiar.kingburguer.auth.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.tiagoaguiar.kingburguer.auth.data.AuthRepositoryImpl
import dev.tiagoaguiar.kingburguer.auth.domain.AuthRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AuthModule {

    @Binds
    @Singleton
    abstract fun providesRepository(authRepositoryImpl: AuthRepositoryImpl): AuthRepository

}