package com.example.filt.Feature.Maestria.Domain.Repositories

import com.example.filt.Feature.Maestria.Domain.Entities.Maestrias

interface MaestriaRepository {
    suspend fun getMaestrias(): List<Maestrias>
}