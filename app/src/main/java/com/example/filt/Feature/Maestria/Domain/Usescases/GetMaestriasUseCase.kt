package com.example.filt.Feature.Maestria.Domain.Usescases

import com.example.filt.Feature.Maestria.Domain.Entities.Maestrias
import com.example.filt.Feature.Maestria.Domain.Repositories.MaestriaRepository
import jakarta.inject.Inject

class GetMaestriasUseCase @Inject constructor(
    private val maestriaRepository: MaestriaRepository
) {

    suspend operator fun invoke(): Result<List<Maestrias>>{
        return try {
            val posts = maestriaRepository.getMaestrias()

            val filteredPosts = posts.filter { it.nombreMaestria.isNotBlank() }

            if (filteredPosts.isEmpty()) {
                Result.failure(Exception("No se encontraron maestrias válidas"))
            } else {
                Result.success(filteredPosts)
            }

        }catch (e: Exception){
            Result.failure(e)
        }
    }
}