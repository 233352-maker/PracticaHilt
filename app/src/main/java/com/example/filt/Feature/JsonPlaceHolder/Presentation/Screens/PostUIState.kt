package com.example.filt.Feature.JsonPlaceHolder.Presentation.Screens

import com.example.filt.Feature.JsonPlaceHolder.Domain.Entities.Posts

data class PostsUIState (
    val isLoading: Boolean = false,
    val posts: List<Posts> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false
)