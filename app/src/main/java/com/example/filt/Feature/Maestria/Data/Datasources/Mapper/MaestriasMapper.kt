package com.example.filt.Feature.Maestria.Data.Datasources.Mapper

import com.example.filt.Feature.Maestria.Data.Datasources.Model.MaestriasDto
import com.example.filt.Feature.Maestria.Domain.Entities.Maestrias

fun MaestriasDto.toDomain(): Maestrias {
    return Maestrias(
        id = this.id,
        miniature_url = this.imagen_miniatura,
        nombreMaestria = this.nombre_maestria,
        salario = this.salario,
        description = this.description,
        cantidad_escuelas = this.cantidad_escuelas
    )
}