package com.example.filt.Feature.Maestria.Presentation.Screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

import com.example.filt.Feature.Maestria.Presentation.Components.CardMaestrias
import com.example.filt.Feature.Maestria.Presentation.ViewModels.MaestriasViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MaestriasScreen(viewModel: MaestriasViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    when {
        uiState.isLoading -> {
            CircularProgressIndicator()
        }
        uiState.error != null -> {
            Text(text = uiState.error ?: "Error", color = Color.Red)
        }
        else -> {
            Column(modifier = Modifier.fillMaxWidth()) {
                uiState.posts.forEach { post ->
                    CardMaestrias(
                        id = post.id,
                        miniature_url = post.miniature_url,
                        nombreMaestria = post.nombreMaestria,
                        salario = post.salario,
                        description = post.description,
                        cantidad_escuelas = post.cantidad_escuelas
                    )
                }
            }
        }
    }
}