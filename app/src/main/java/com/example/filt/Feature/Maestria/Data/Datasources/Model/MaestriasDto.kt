package com.example.filt.Feature.Maestria.Data.Datasources.Model

import com.google.gson.annotations.SerializedName

data class MaestriasDto(
    val id: Int,
    val imagen_miniatura: String,
    val nombre_maestria: String,
    val salario: Int,
    val description: String,
    val cantidad_escuelas: Int
)

data class MaestriasResponseDto(
    @SerializedName("Areas del area de Software")
    val areasSoftware: List<MaestriasDto>? = null,
)