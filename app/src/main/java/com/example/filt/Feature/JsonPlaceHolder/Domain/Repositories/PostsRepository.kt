package com.example.filt.Feature.JsonPlaceHolder.Domain.Repositories

import com.example.filt.Feature.JsonPlaceHolder.Domain.Entities.Posts

interface PostsRepository {
    suspend fun getPosts(): List<Posts>
}