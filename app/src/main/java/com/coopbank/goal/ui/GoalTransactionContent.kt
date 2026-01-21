package com.coopbank.goal.ui
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.coopbank.goal.data.state.GoalTransactionState
import com.coopbank.goal.data.state.TransactionMethod
import com.coopbank.goal.viewmodel.GoalTransactionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GoalTransactionContent(
    state: GoalTransactionState,
    onMethodSelect: (TransactionMethod) -> Unit,
    onPhoneChange: (String) -> Unit,
    onAmountChange: (String) -> Unit,
    onBackClick: () -> Unit,
    onCloseClick: () -> Unit,
    onActionClick: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                // Dynamic Title
                title = { Text(if (state.isDeposit) "Deposit" else "Withdraw", color = Color.White, fontSize = 18.sp) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = onCloseClick) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF003311))
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {

            Text("Goal Name", fontSize = 14.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedBoxWithDropdown(text = state.goalName)

            Text(
                "Available balance: ${state.availableGoalBalance}",
                color = Color(0xFF7CB342),
                fontSize = 12.sp,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Dynamic "Fund from" vs "Withdraw to"
            Text(
                if (state.isDeposit) "Fund from:" else "Withdraw to:",
                fontSize = 14.sp,
                color = Color.Gray
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = state.transactionMethod == TransactionMethod.COOP_ACCOUNT,
                    onClick = { onMethodSelect(TransactionMethod.COOP_ACCOUNT) },
                    colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF7CB342))
                )
                Text("Coop Account", fontWeight = FontWeight.Bold, color = Color(0xFF7CB342))

                Spacer(modifier = Modifier.width(16.dp))

                RadioButton(
                    selected = state.transactionMethod == TransactionMethod.MPESA,
                    onClick = { onMethodSelect(TransactionMethod.MPESA) },
                    colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF7CB342))
                )
                Text("M-PESA", color = Color.Gray)
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (state.transactionMethod == TransactionMethod.COOP_ACCOUNT) {
                // Dynamic Label for Account
                Text(if (state.isDeposit) "Credit Account" else "Withdraw to:", fontSize = 14.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(8.dp))
                CreditAccountDropdown(state)
                Text(
                    "Available balance: ${state.creditAccountBalance}",
                    color = Color(0xFF7CB342),
                    fontSize = 12.sp,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            } else {
                Text("Phone Number", fontSize = 14.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = state.phoneNumber,
                    onValueChange = onPhoneChange,
                    modifier = Modifier.fillMaxWidth(),
                    trailingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = Color.Gray) },
                    shape = RoundedCornerShape(8.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Dynamic Amount Label
            Text(if (state.isDeposit) "Amount to deposit" else "Amount to withdraw", fontSize = 14.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = state.amount,
                onValueChange = onAmountChange,
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(start = 12.dp)) {
                        Text("KES", fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(modifier = Modifier.width(1.dp).height(24.dp).background(Color.LightGray))
                    }
                },
                shape = RoundedCornerShape(8.dp)
            )

            Spacer(modifier = Modifier.weight(1f))

            // Dynamic Button Text
            Button(
                onClick = onActionClick,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7CB342))
            ) {
                Text(if (state.isDeposit) "Deposit" else "Withdraw", fontSize = 18.sp, color = Color.White)
            }
        }
    }
}

@Composable
fun OutlinedBoxWithDropdown(text: String) {
    Box(modifier = Modifier.fillMaxWidth().border(1.dp, Color.LightGray, RoundedCornerShape(8.dp)).padding(16.dp)) {
        Text(text, fontWeight = FontWeight.Bold)
        Icon(Icons.Default.ArrowDropDown, null, modifier = Modifier.align(Alignment.CenterEnd))
    }
}

@Composable
fun CreditAccountDropdown(state: GoalTransactionState) {
    Box(modifier = Modifier.fillMaxWidth().border(1.dp, Color.LightGray, RoundedCornerShape(8.dp)).padding(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            // Using the requested image name 'atm_card'
            Image(
                painter = painterResource(id = android.R.drawable.ic_menu_agenda), // Replace with R.drawable.atm_card
                contentDescription = null,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(state.creditAccountName, color = Color.Gray, fontSize = 12.sp)
                Text(state.creditAccountNumber, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
        }
        Icon(Icons.Default.ArrowDropDown, null, modifier = Modifier.align(Alignment.CenterEnd))
    }
}


@Composable
fun GoalTransactionScreen(
    // isDeposit is no longer needed as a parameter here if VM handles it,
    // but you can keep it if you need it for specific UI logic
    onBack: () -> Unit,
    viewModel: GoalTransactionViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    // Just observe success to navigate back
    LaunchedEffect(state.isSuccess) {
        if (state.isSuccess) {
            onBack()
        }
    }

    GoalTransactionContent(
        state = state,
        onMethodSelect = viewModel::onTransactionMethodChanged,
        onPhoneChange = viewModel::onPhoneNumberChanged,
        onAmountChange = viewModel::onAmountChanged,
        onBackClick = onBack,
        onCloseClick = onBack,
        onActionClick = viewModel::executeTransaction
    )
}



@Preview(showBackground = true)
@Composable
fun PreviewDeposit() {
    GoalTransactionContent(
        state = GoalTransactionState(
            isDeposit = true,
            transactionMethod = TransactionMethod.MPESA
        ),
        onMethodSelect = {},
        onPhoneChange = {},
        onAmountChange = {},
        onBackClick = {},
        onCloseClick = {},
        onActionClick = {}
    )
}