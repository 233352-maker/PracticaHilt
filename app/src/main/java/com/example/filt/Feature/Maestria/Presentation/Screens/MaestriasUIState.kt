package com.example.filt.Feature.Maestria.Presentation.Screens

import com.example.filt.Feature.Maestria.Domain.Entities.Maestrias

data class MaestriasUIState (
    val isLoading: Boolean = false,
    val posts: List<Maestrias> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false
)