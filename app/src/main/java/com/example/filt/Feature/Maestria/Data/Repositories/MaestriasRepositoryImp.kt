package com.example.filt.Feature.Maestria.Data.Repositories

import android.util.Log
import com.example.filt.Feature.Maestria.Data.Datasources.Api.MaestriasApi
import com.example.filt.Feature.Maestria.Data.Datasources.Mapper.toDomain
import com.example.filt.Feature.Maestria.Domain.Repositories.MaestriaRepository
import javax.inject.Inject
import com.example.filt.Feature.Maestria.Domain.Entities.Maestrias
class MaestriasRepositoryImp @Inject constructor(
    private val api: MaestriasApi
): MaestriaRepository {

    override suspend fun getMaestrias(): List<Maestrias> {
        val response = api.getAll()
        val lista = response.areasSoftware ?: emptyList()
        Log.d("MaestriasRepo", "Total: ${lista.size}")
        return lista.map { it.toDomain() }
    }
}