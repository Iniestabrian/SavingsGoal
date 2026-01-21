package com.coopbank.goal.data




data class CreateGoalUiState(
    val createdGoalId: Long? = null,
    val goalName: String = "",
    val targetAmount: String = "",
    val targetDate: String = "",
    val selectedCategory: String = "Family",
    val isCategoryExpanded: Boolean = false,
    val showSuccessDialog: Boolean = false,

    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null,


    val goalNameError: String? = null,
    val targetAmountError: String? = null,
    val targetDateError: String? = null,
)
