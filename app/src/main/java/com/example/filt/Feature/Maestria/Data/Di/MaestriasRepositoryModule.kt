package com.example.filt.Feature.Maestria.Data.Di

import com.example.filt.Core.Di.MaestriasRetrofit
import com.example.filt.Feature.Maestria.Data.Datasources.Api.MaestriasApi
import com.example.filt.Feature.Maestria.Data.Repositories.MaestriasRepositoryImp
import com.example.filt.Feature.Maestria.Domain.Repositories.MaestriaRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class MaestriasRepositoryModule {
    @Binds
    abstract fun bindMaestriaRepository(
        maestriasRepositoryImp: MaestriasRepositoryImp
    ): MaestriaRepository
}