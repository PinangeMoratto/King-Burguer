package dev.tiagoaguiar.kingburguer.core.di

import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dev.tiagoaguiar.kingburguer.core.api.KingBurguerService
import dev.tiagoaguiar.kingburguer.core.data.KingBurguerLocalDataSource
import dev.tiagoaguiar.kingburguer.core.data.KingBurguerLocalStorage
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    // SingletonComponent -> voce quer uma instancia UNICA do app (Retrofit, Room, Repository)
    // ActivityComponent  -> algo acontece na activity (viva)
    // ActivityRetainedComponent -> Sobrevive a mudança de orientação, ciclo da activity
    // ViewModelComponent -> A dependencia é espeficia de um viewModel (Use Case)
    // FragmentComponent -> ...  Fragment
    // ViewComponent -> Custom Views
    // ServiceComponent -> exigem Service

    const val BASE_URL = "https://hades.tiagoaguiar.co/kingburguer/"

    @Provides // FORNECER
    @Singleton // UMA UNICA INSTANCIA
    fun providesService(): KingBurguerService {
        val logger = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val clientOk = OkHttpClient.Builder()
            .addInterceptor(logger)
            .build()

        val gson = GsonBuilder()
            .setDateFormat("yyyy-MM-dd'T'HH:mm:ss")
            .create()

        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(clientOk)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(KingBurguerService::class.java)
    }

    @Provides
    @Singleton
    fun providesLocalDataSource(localStorage: KingBurguerLocalStorage): KingBurguerLocalDataSource {
        return KingBurguerLocalDataSource(localStorage)
    }

}