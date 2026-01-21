package com.coopbank.goal.ui.home

import com.coopbank.goal.viewmodel.HomeViewModel


import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    HomeContent(
        state = uiState,
        onGoalCardClick = {
            navController.navigate("create_goal")
        },
        onAdClick = { imageId ->

        },
        onDismissError = {
            viewModel.onDismissError()
        }
    )
}