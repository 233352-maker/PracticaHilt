package com.example.filt.Feature.JsonPlaceHolder.Data.Repositories

import android.util.Log
import com.example.filt.Feature.JsonPlaceHolder.Data.DataSources.Api.JsonPlaceHolderApi
import com.example.filt.Feature.JsonPlaceHolder.Data.DataSources.Mapper.toDomain
import com.example.filt.Feature.JsonPlaceHolder.Domain.Repositories.PostsRepository
import javax.inject.Inject
import com.example.filt.Feature.JsonPlaceHolder.Domain.Entities.Posts
class PostsRepositoryImpl @Inject constructor(
    private val api: JsonPlaceHolderApi
) : PostsRepository {

    override suspend fun getPosts(): List<Posts> {
        val response = api.getPosts()
        Log.d("JsonPlaceHolder",response.toString())
        return response.map { it.toDomain() }
    }
}