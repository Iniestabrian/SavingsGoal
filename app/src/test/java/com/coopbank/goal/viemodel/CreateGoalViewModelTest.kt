package com.coopbank.goal.viemodel

import com.coopbank.goal.domain.usecase.CreateGoalUseCase
import com.coopbank.goal.domain.repository.Results
import com.coopbank.goal.viewmodel.CreateGoalViewModel
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CreateGoalViewModelTest {

    private lateinit var viewModel: CreateGoalViewModel
    private val createGoalUseCase: CreateGoalUseCase = mockk()

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = CreateGoalViewModel(createGoalUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `create goal success updates uiState correctly`() = runTest {
        // GIVEN
        coEvery {
            createGoalUseCase("Trip", 5000.0)
        } returns Results.Success(Unit)

        viewModel.onGoalNameChange("Trip")
        viewModel.onTargetAmountChange("5000")

        // WHEN
        viewModel.onCreateGoalClick()
        testDispatcher.scheduler.advanceUntilIdle()

        // THEN
        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertTrue(state.isSuccess)
        assertTrue(state.showSuccessDialog)
        assertNull(state.errorMessage)
    }

    @Test
    fun `create goal error updates uiState with error`() = runTest {
        // GIVEN
        coEvery {
            createGoalUseCase(any(), any())
        } returns Results.Error("Insert failed")

        viewModel.onGoalNameChange("Trip")
        viewModel.onTargetAmountChange("5000")

        // WHEN
        viewModel.onCreateGoalClick()
        testDispatcher.scheduler.advanceUntilIdle()

        // THEN
        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertFalse(state.isSuccess)
        assertEquals("Insert failed", state.errorMessage)
        assertFalse(state.showSuccessDialog)
    }

    @Test
    fun `validation fails when goal name empty`() = runTest {
        // WHEN
        viewModel.onTargetAmountChange("5000")
        viewModel.onCreateGoalClick()

        // THEN
        val state = viewModel.uiState.value
        assertEquals("Goal name is required", state.goalNameError)
        assertFalse(state.isLoading)
    }
}
