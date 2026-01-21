package com.coopbank.goal.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.coopbank.goal.R
import com.coopbank.goal.data.SavingsGoal
import com.coopbank.goal.data.source.local.entity.toGoalItem
import com.coopbank.goal.data.source.local.entity.toUiState
import com.coopbank.goal.data.state.GoalItem
import com.coopbank.goal.data.state.GoalsUiState
import com.coopbank.goal.data.state.TransactionFilter
import com.coopbank.goal.data.state.TransactionItemState
import com.coopbank.goal.data.state.TransactionType
import com.coopbank.goal.domain.repository.GoalsRepository
import com.coopbank.goal.domain.usecase.GetMyGoalsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


@HiltViewModel
class GoalsViewModel @Inject constructor(
    private val getMyGoalsUseCase: GetMyGoalsUseCase,
    private val repository: GoalsRepository // To get transactions
)
    : ViewModel() {

    private val _uiState = MutableStateFlow(GoalsUiState())
    val uiState: StateFlow<GoalsUiState> = _uiState.asStateFlow()

    // Filter state
    private val _selectedFilter = MutableStateFlow(TransactionFilter.ALL)

    init {

        observeGoals()
        observeAndFilterTransactions()
    }




    private fun observeGoals() {
        viewModelScope.launch {
            getMyGoalsUseCase()
                .map { goals ->
                    goals.map { it.toGoalItem() } // Domain → UI
                }
                .collect { goalItems ->
                    _uiState.update {
                        it.copy(goals = goalItems, isLoading = false)
                    }
                }
        }
    }


    // GoalsViewModel.kt

    private fun observeAndFilterTransactions() {
        combine(repository.getTransactions(), _selectedFilter) { transactions, filter ->
            // 1. Filter the domain list
            val filteredList = when (filter) {
                TransactionFilter.ALL -> transactions
                TransactionFilter.DEPOSITS -> transactions.filter { it.isDeposit }
                TransactionFilter.WITHDRAWALS -> transactions.filter { !it.isDeposit }
            }

            // 2. Map domain models to your specific TransactionItemState
            _uiState.update { it.copy(
                transactions = filteredList.map { it.toUiState() },
                selectedFilter = filter
            ) }
        }.launchIn(viewModelScope)
    }





    fun onFilterSelected(filter: TransactionFilter) {
        // This trigers the 'combine' block above
        _selectedFilter.value = filter
    }

    fun toggleVisibility() {
        _uiState.update { it.copy(isAmountVisible = !it.isAmountVisible) }
    }


}