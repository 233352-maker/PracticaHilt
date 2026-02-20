package com.example.filt.Core.Di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkMaestriasModule {
    @Provides
    @Singleton
    @MaestriasRetrofit
    fun providerMaestriasRetrofit(): Retrofit{
        return Retrofit.Builder()
            .baseUrl("http://44.205.196.102:8000/api/v1/maestrias/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}