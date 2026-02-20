package com.example.filt.Feature.Maestria.Data.Datasources.Api

import com.example.filt.Feature.Maestria.Data.Datasources.Model.MaestriasResponseDto
import retrofit2.http.GET

interface MaestriasApi {
    @GET("getAll")
    suspend fun getAll(): MaestriasResponseDto
}