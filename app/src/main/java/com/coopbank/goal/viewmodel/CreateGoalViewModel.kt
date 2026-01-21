package com.coopbank.goal.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.coopbank.goal.data.CreateGoalUiState
import com.coopbank.goal.data.SavingsGoal
import com.coopbank.goal.domain.repository.Results
import com.coopbank.goal.domain.usecase.CreateGoalUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch





@HiltViewModel
class CreateGoalViewModel @Inject constructor(
    private val createGoalUseCase: CreateGoalUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CreateGoalUiState())
    val uiState: StateFlow<CreateGoalUiState> = _uiState

    fun onGoalNameChange(value: String) {
        _uiState.update { it.copy(goalName = value) }
    }

    fun onTargetAmountChange(value: String) {
        _uiState.update { it.copy(targetAmount = value) }
    }

    fun onTargetDateChange(value: String) {
        _uiState.update { it.copy(targetDate = value) }
    }

    fun onCategoryChange(value: String) {
        _uiState.update {
            it.copy(selectedCategory = value, isCategoryExpanded = false)
        }
    }

    fun onCategoryExpandedChange(expanded: Boolean) {
        _uiState.update { it.copy(isCategoryExpanded = expanded) }
    }

    fun onCreateGoalClick() {
        val state = _uiState.value

        val nameError = if (state.goalName.isBlank()) "Goal name is required" else null
        val amountError = when {
            state.targetAmount.isBlank() -> "Target amount is required"
            state.targetAmount.toDoubleOrNull() == null -> "Enter a valid number"
            state.targetAmount.toDouble() <= 0 -> "Amount must be greater than 0"
            else -> null
        }
        val dateError = if (state.targetDate.isBlank()) "Select a target date" else null

        if (nameError != null || amountError != null || dateError != null) {
            _uiState.update {
                it.copy(
                    goalNameError = nameError,
                    targetAmountError = amountError,
                    targetDateError = dateError
                )
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            val result = createGoalUseCase(
                state.goalName,
                state.targetAmount.toDoubleOrNull() ?: 0.0
            )

            when (result) {
                is Results.Success -> {
                    val newId = result.data

                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isSuccess = true,
                            createdGoalId = newId,
                            showSuccessDialog = true
                        )
                    }
                }

                is Results.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = result.message
                        )
                    }
                }

                else -> {}
            }
        }
    }

    fun clearUiEvents() {
        _uiState.update {
            it.copy(
                isLoading = false,
                isSuccess = false,
                errorMessage = null,
                showSuccessDialog = false
            )
        }
    }

    fun resetForm() {
        _uiState.value = CreateGoalUiState()
    }




    fun onDismissDialog() {
        _uiState.update { it.copy(showSuccessDialog = false) }
    }

    fun onDismissError() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}
