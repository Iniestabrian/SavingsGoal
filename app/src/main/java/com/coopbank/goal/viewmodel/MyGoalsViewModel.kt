/*
package com.coopbank.goal.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.coopbank.goal.data.SavingsGoal
import com.coopbank.goal.domain.usecase.GetMyGoalsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class MyGoalsViewModel @Inject constructor(
    private val getMyGoalsUseCase: GetMyGoalsUseCase
) : ViewModel() {

    // Expose the list of goals as a StateFlow for Compose
    val goals: StateFlow<List<SavingsGoal>> = getMyGoalsUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )
}
*/
