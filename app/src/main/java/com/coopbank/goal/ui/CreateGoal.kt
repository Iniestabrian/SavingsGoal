package com.coopbank.goal.ui

import android.app.DatePickerDialog
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Error
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.coopbank.goal.data.CreateGoalUiState
import com.coopbank.goal.viewmodel.CreateGoalViewModel
import java.util.Calendar
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateGoalContent(
    modifier: Modifier = Modifier,
    uiState: CreateGoalUiState,
    onGoalNameChange: (String) -> Unit,
    onTargetAmountChange: (String) -> Unit,
    onTargetDateChange: (String) -> Unit,
    onCategoryChange: (String) -> Unit,
    onCategoryExpandedChange: (Boolean) -> Unit,
    onCreateGoalClick: () -> Unit,
    onDismissDialog: () -> Unit,
    onDismissError: () -> Unit,
    onNavigateAfterSuccess: () -> Unit
) {
    val context = LocalContext.current
    val categories = listOf("Family", "Travelling", "Health", "Education", "Personal")

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp)
    ) {

        OutlinedTextField(
            value = uiState.goalName,
            onValueChange = onGoalNameChange,
            label = { Text("Goal Name") },
            colors = cleanOutlinedTextFieldColors(),
            isError = uiState.goalNameError != null,
            supportingText = {
                uiState.goalNameError?.let {
                    Text(it, color = MaterialTheme.colorScheme.error)
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        ExposedDropdownMenuBox(
            expanded = uiState.isCategoryExpanded,
            onExpandedChange = onCategoryExpandedChange,
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = uiState.selectedCategory,
                onValueChange = {},
                readOnly = true,
                label = { Text("Goal Category") },
                colors = cleanOutlinedTextFieldColors(),
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = uiState.isCategoryExpanded
                    )
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = uiState.isCategoryExpanded,
                onDismissRequest = { onCategoryExpandedChange(false) }
            ) {
                categories.forEach { category ->
                    DropdownMenuItem(
                        text = { Text(category) },
                        onClick = { onCategoryChange(category) }
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = uiState.targetAmount,
            onValueChange = onTargetAmountChange,
            label = { Text("Target Amount") },
            colors = cleanOutlinedTextFieldColors(),
            isError = uiState.targetAmountError != null,
            supportingText = {
                uiState.targetAmountError?.let {
                    Text(it, color = MaterialTheme.colorScheme.error)
                }
            },
            leadingIcon = {
                Text("KES | ", fontWeight = FontWeight.Bold, color = Color.Black)
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = uiState.targetDate,
            onValueChange = {},
            readOnly = true,
            label = { Text("Savings Target Date") },
            colors = cleanOutlinedTextFieldColors(),
            isError = uiState.targetDateError != null,
            supportingText = {
                uiState.targetDateError?.let {
                    Text(it, color = MaterialTheme.colorScheme.error)
                }
            },
            trailingIcon = {
                IconButton(onClick = {
                    val calendar = Calendar.getInstance()
                    DatePickerDialog(
                        context,
                        { _, y, m, d ->
                            onTargetDateChange("$d/${m + 1}/$y")
                        },
                        calendar.get(Calendar.YEAR),
                        calendar.get(Calendar.MONTH),
                        calendar.get(Calendar.DAY_OF_MONTH)
                    ).show()
                }) {
                    Icon(Icons.Default.DateRange, null, tint = BrandGreen)
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.weight(1f))

        Button(
            onClick = onCreateGoalClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BrandGreen),
            shape = RoundedCornerShape(12.dp),
            enabled = !uiState.isLoading
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    color = Color.White,
                    strokeWidth = 2.dp
                )
            } else {
                Text("Create a Goal", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }

    // ---- ERROR DIALOG ----
    uiState.errorMessage?.let { message ->
        ErrorDialog(
            message = message,
            onDismiss = onDismissError
        )
    }

    if (uiState.showSuccessDialog) {
        SuccessDialog(
            goalName = uiState.goalName,
            onDismiss = {
                onDismissDialog()
                onNavigateAfterSuccess()
            }
        )
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateGoalScreen(
    navController: NavHostController,
    viewModel: CreateGoalViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        containerColor = Color.White,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Create a Goal", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, null, tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.Close, null, tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = DarkHeaderGreen
                )
            )
        }
    ) { padding ->

        CreateGoalContent(
            modifier = Modifier.padding(padding),
            uiState = uiState,
            onGoalNameChange = viewModel::onGoalNameChange,
            onTargetAmountChange = viewModel::onTargetAmountChange,
            onTargetDateChange = viewModel::onTargetDateChange,
            onCategoryChange = viewModel::onCategoryChange,
            onCategoryExpandedChange = viewModel::onCategoryExpandedChange,
            onCreateGoalClick = viewModel::onCreateGoalClick,
            onDismissDialog = viewModel::onDismissDialog,
            onDismissError = viewModel::onDismissError,
            onNavigateAfterSuccess = {
                navController.navigate("goal_list")
            }
        )
    }
}










@Preview(showBackground = true)
@Composable
fun CreateGoalPreview() {
    CreateGoalContent(
        uiState = CreateGoalUiState(
            goalName = "Bubai Trip",
            targetAmount = "10000",
            targetDate = "24/12/2026",
            selectedCategory = "Travelling"
        ),
        onGoalNameChange = {},
        onTargetAmountChange = {},
        onTargetDateChange = { },
        onCategoryChange = {},
        onCategoryExpandedChange = {},
        onCreateGoalClick = {},
        onDismissDialog = {},
        onNavigateAfterSuccess = {  },
        onDismissError = {}
    )
}






@Composable
fun SuccessDialog(
    goalName: String = "Dubai Trip",
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // 1️⃣ Success Icon
                Surface(
                    modifier = Modifier.size(80.dp),
                    shape = CircleShape,
                    color = BrandGreen,
                    shadowElevation = 6.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(45.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // 2️⃣ Goal Title
                Text(
                    text = "$goalName Goal",
                    color = BrandGreen,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                // 3️⃣ Success Subtitle
                Text(
                    text = "Created Successfully",
                    color = Color.DarkGray,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 4.dp),
                    textAlign = TextAlign.Center
                )

                // 4️⃣ Description
                Text(
                    text = "You are one step closer to reaching your target",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    modifier = Modifier.padding(top = 16.dp, bottom = 24.dp),
                    textAlign = TextAlign.Center
                )

                // 5️⃣ Action Button
                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandGreen),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "Go to My Goals",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}








@Composable
fun ErrorDialog(
    message: String,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.Error,
                    contentDescription = null,
                    tint = Color.Red,
                    modifier = Modifier.size(48.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Something went wrong",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = message,
                    fontSize = 14.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = onDismiss,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandGreen),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("OK", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}



@Composable
fun cleanOutlinedTextFieldColors() = TextFieldDefaults.colors(
    focusedTextColor = Color.Black,
    unfocusedTextColor = Color.Black,
    focusedContainerColor = Color.White,
    unfocusedContainerColor = Color.White,
    focusedIndicatorColor = BrandGreen,
    unfocusedIndicatorColor = Color.Gray,
    focusedLabelColor = BrandGreen,
    unfocusedLabelColor = Color.Gray,
    cursorColor = BrandGreen,


    errorIndicatorColor = MaterialTheme.colorScheme.error,
    errorLabelColor = MaterialTheme.colorScheme.error,
    errorCursorColor = BrandGreen,

    errorTextColor = Color.Black,
    errorContainerColor = Color.White
)












