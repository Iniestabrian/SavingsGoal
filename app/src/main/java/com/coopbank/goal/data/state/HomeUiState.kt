package com.coopbank.goal.data.state



data class HomeUiState(
    val userName: String = "There!",
    val welcomeMessage: String = "It's a good day to save",
    val isLoading: Boolean = false,
    val error: String? = null
)