package com.coopbank.goal.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.coopbank.goal.data.state.GoalTransactionState
import com.coopbank.goal.data.state.TransactionMethod
import com.coopbank.goal.domain.repository.GoalsRepository
import com.coopbank.goal.domain.repository.Results
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class GoalTransactionViewModel @Inject constructor(
    private val repository: GoalsRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {


    private val goalId: Int = savedStateHandle.get<String>("goalId")?.toInt() ?: 0
    private val isDepositArg: Boolean = savedStateHandle.get<Boolean>("isDeposit") ?: true

    private val _uiState = MutableStateFlow(GoalTransactionState(isDeposit = isDepositArg))
    val uiState: StateFlow<GoalTransactionState> = _uiState.asStateFlow()



    init {
        loadGoalData()
    }

    private fun loadGoalData() {
        viewModelScope.launch {
            val goal = repository.getGoalById(goalId)
            goal?.let {
                _uiState.update { state ->
                    state.copy(
                        goalName = it.name,
                        // ACCURATE BALANCE: Update with the real value from DB
                        availableGoalBalance = "${String.format("%.2f", it.currentBalance)} KES"
                    )
                }
            }
        }
    }

    fun onTransactionMethodChanged(method: TransactionMethod) {
        _uiState.update { it.copy(transactionMethod = method) }
    }

    fun onPhoneNumberChanged(number: String) {
        _uiState.update { it.copy(phoneNumber = number) }
    }

    fun onAmountChanged(amount: String) {
        _uiState.update { it.copy(amount = amount) }
    }

    fun onDismissError() {
        _uiState.update { it.copy(error = null) }
    }

    fun executeTransaction() {
        val state = _uiState.value
        val amountDouble = state.amount.toDoubleOrNull() ?: 0.0

        if (amountDouble <= 0) {
            _uiState.update { it.copy(error = "Please enter a valid amount") }
            return
        }
// LOGIC: Select the correct account string based on the chosen method
        val selectedAccount = if (state.transactionMethod == TransactionMethod.COOP_ACCOUNT) {
            state.creditAccountNumber // "011090..."
        } else {
            state.phoneNumber //  "071234..."
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            // PASS the selected account to the repository
            val result = repository.executeTransaction(
                goalId = goalId,
                amount = amountDouble,
                account = selectedAccount, // Updated call
                isDeposit = isDepositArg
            )

            when (result) {
                is Results.Success -> {
                    _uiState.update { it.copy(isLoading = false, isSuccess = true) }
                }
                is Results.Error -> {
                    _uiState.update { it.copy(isLoading = false, error = result.message) }
                }

                else -> {}
            }
        }
    }
}