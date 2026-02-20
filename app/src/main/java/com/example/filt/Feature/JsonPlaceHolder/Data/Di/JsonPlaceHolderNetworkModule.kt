package com.example.filt.Feature.JsonPlaceHolder.Data.Di

import com.example.filt.Core.Di.JsonPlaceHolderRetrofit
import com.example.filt.Feature.JsonPlaceHolder.Data.DataSources.Api.JsonPlaceHolderApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object JsonPlaceHolderNetworkModule {
    @Provides
    @Singleton
    fun provideJsonPlaceHolderApi(@JsonPlaceHolderRetrofit retrofit: Retrofit): JsonPlaceHolderApi {
        return retrofit.create(JsonPlaceHolderApi::class.java)
    }
}