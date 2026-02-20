package com.example.filt.Feature.JsonPlaceHolder.Data.DataSources.Api

import com.example.filt.Feature.JsonPlaceHolder.Data.DataSources.Models.PostsDto
import retrofit2.http.GET

interface JsonPlaceHolderApi {
    @GET("posts")
    suspend fun getPosts(): List<PostsDto>
}