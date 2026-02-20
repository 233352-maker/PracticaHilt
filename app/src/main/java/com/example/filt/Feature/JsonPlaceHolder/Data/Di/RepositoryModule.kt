package com.example.filt.Feature.JsonPlaceHolder.Data.Di

import com.example.filt.Core.Di.JsonPlaceHolderRetrofit
import com.example.filt.Feature.JsonPlaceHolder.Data.DataSources.Api.JsonPlaceHolderApi
import com.example.filt.Feature.JsonPlaceHolder.Data.Repositories.PostsRepositoryImpl
import com.example.filt.Feature.JsonPlaceHolder.Domain.Repositories.PostsRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindPostsRepository(
        postsRepositoryImpl: PostsRepositoryImpl
    ): PostsRepository
}