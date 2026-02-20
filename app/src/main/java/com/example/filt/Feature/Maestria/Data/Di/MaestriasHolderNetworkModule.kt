package com.example.filt.Feature.Maestria.Data.Di

import com.example.filt.Core.Di.MaestriasRetrofit
import com.example.filt.Feature.Maestria.Data.Datasources.Api.MaestriasApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MaestriasHolderNetworkModule {
    @Provides
    @Singleton
    fun provideJsonPlaceHolderApi(@MaestriasRetrofit retrofit: Retrofit): MaestriasApi {
        return retrofit.create(MaestriasApi::class.java)
    }
}