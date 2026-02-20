package com.example.filt.Feature.JsonPlaceHolder.Data.DataSources.Mapper

import com.example.filt.Feature.JsonPlaceHolder.Data.DataSources.Models.PostsDto
import com.example.filt.Feature.JsonPlaceHolder.Domain.Entities.Posts

fun PostsDto.toDomain(): Posts {
    return Posts(
        id = this.id,
        title = this.title,
        body = this.body
    )
}