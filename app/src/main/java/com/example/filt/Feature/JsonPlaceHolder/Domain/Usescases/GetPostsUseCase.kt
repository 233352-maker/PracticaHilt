package com.example.filt.Feature.JsonPlaceHolder.Domain.Usescases

import com.example.filt.Feature.JsonPlaceHolder.Domain.Entities.Posts
import com.example.filt.Feature.JsonPlaceHolder.Domain.Repositories.PostsRepository
import javax.inject.Inject

class GetPostsUseCase @Inject constructor(
    private val repository: PostsRepository
) {

    suspend operator fun invoke(): Result<List<Posts>> {
        return try {
            val posts = repository.getPosts()

            val filteredPosts = posts.filter { it.title.isNotBlank() }

            if (filteredPosts.isEmpty()) {
                Result.failure(Exception("No se encontraron post válidos"))
            } else {
                Result.success(filteredPosts)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}