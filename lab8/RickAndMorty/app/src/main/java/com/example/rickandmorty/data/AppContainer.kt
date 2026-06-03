package com.example.rickandmorty.data

import com.example.rickandmorty.data.network.RickAndMortyApiService
import com.example.rickandmorty.data.repository.DefaultRickAndMortyRepository
import com.example.rickandmorty.data.repository.RickAndMortyRepository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface AppContainer {
    val rickAndMortyRepository: RickAndMortyRepository
}

class DefaultAppContainer : AppContainer {
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BASIC
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val retrofitService: RickAndMortyApiService by lazy {
        retrofit.create(RickAndMortyApiService::class.java)
    }

    override val rickAndMortyRepository: RickAndMortyRepository by lazy {
        DefaultRickAndMortyRepository(retrofitService)
    }

    private companion object {
        private const val BASE_URL = "https://rickandmortyapi.com/api/"
    }
}
