package com.coopbank.goal.ui


import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.coopbank.goal.data.state.GoalItem
import com.coopbank.goal.data.state.GoalsUiState
import com.coopbank.goal.data.state.TransactionFilter
import com.coopbank.goal.data.state.TransactionItemState
import com.coopbank.goal.data.state.TransactionType
import com.coopbank.goal.viewmodel.GoalsViewModel
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Person

@Composable
fun GoalsContent(
    state: GoalsUiState,
    onAddGoal: () -> Unit,
    onToggleVisibility: () -> Unit,
    onFilterSelect: (TransactionFilter) -> Unit,
    onDeposit: (String) -> Unit,
    onWithdraw: (String) -> Unit
) {
    val brandGreen = Color(0xFF7CB342)

    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        // Header
        HeaderSection(state.userName)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // My Goals Title
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("My Goals", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    TextButton(onClick = onAddGoal) {
                        Icon(Icons.Default.Add, contentDescription = null, tint = brandGreen, modifier = Modifier.size(18.dp))
                        Text("Add a Goal", color = brandGreen, fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Goal Cards

            item {
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = 16.dp), // Padding at start and end of scroll
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.goals) { goal ->
                        GoalCard(
                            goal = goal,
                            modifier = Modifier.width(340.dp), // Fixed width so cards scroll horizontally
                            isVisible = state.isAmountVisible,
                            onToggleVisibility = onToggleVisibility,
                            onDeposit = { onDeposit(goal.id) },
                            onWithdraw = { onWithdraw(goal.id) }
                        )
                    }
                }
            }


            // Transaction History Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text("Transaction History", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text("View all", color = brandGreen, fontSize = 14.sp, textDecoration = null)
                }
            }

            // Filter Chips
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TransactionFilterChip("All", state.selectedFilter == TransactionFilter.ALL) { onFilterSelect(TransactionFilter.ALL) }
                    TransactionFilterChip("Deposits", state.selectedFilter == TransactionFilter.DEPOSITS) { onFilterSelect(TransactionFilter.DEPOSITS) }
                    TransactionFilterChip("Withdrawals", state.selectedFilter == TransactionFilter.WITHDRAWALS) { onFilterSelect(TransactionFilter.WITHDRAWALS) }
                }
            }

            // Transaction List
            items(state.transactions) { transaction ->
                TransactionListItem(transaction)
            }
        }
    }
}

@Composable
fun HeaderSection(userName: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .background(Color(0xFF003311)) // Dark green background
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(56.dp).clip(CircleShape).background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                // Profile placeholder
              //  Icon(painterResource(id = android.R.drawable.ic_menu_report_image), contentDescription = null, modifier = Modifier.size(40.dp))
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = Color.Gray,
                    modifier = Modifier.size(40.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text("Hello $userName", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text("It's a good day to save", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun GoalCard(
    goal: GoalItem,
    isVisible: Boolean,
    onToggleVisibility: () -> Unit,
    onDeposit: () -> Unit,
    onWithdraw: () -> Unit,
    modifier: Modifier = Modifier // Added modifier to accept width
) {
    Box(
        modifier = modifier
            .heightIn(min = 210.dp) // Minimum height for that "chunky" look
            .clip(RoundedCornerShape(12.dp))
    ) {
        // Background Image
        Image(
            painter = painterResource(id = goal.backgroundImage),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )

        Column(modifier = Modifier.padding(16.dp)) {
            // Header
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(goal.title, color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                Icon(Icons.Default.MoreVert, null, tint = Color.White)
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Balance
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = if (isVisible) goal.balance else "••••••",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(" ${goal.currency}", color = Color.White, fontSize = 18.sp)
                Spacer(modifier = Modifier.width(12.dp))
                Icon(
                    imageVector = if (isVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                    contentDescription = null,
                    tint = Color.White.copy(alpha = 0.6f),
                    modifier = Modifier.size(20.dp).clickable { onToggleVisibility() }
                )
            }

            Spacer(modifier = Modifier.weight(1f)) // Pushes buttons to bottom

            // Progress Section
            Column(modifier = Modifier.fillMaxWidth()) {
                LinearProgressIndicator(
                    progress = goal.progress,
                    modifier = Modifier.fillMaxWidth().height(4.dp).clip(CircleShape),
                    color = Color.White,
                    trackColor = Color.White.copy(alpha = 0.3f)
                )
                Text(
                    text = "${(goal.progress * 100).toInt()}.00 %",
                    color = Color.White,
                    fontSize = 10.sp,
                    modifier = Modifier.align(Alignment.End).padding(top = 4.dp)
                )
            }

            // Target Amount
            Row {
                Text("Target Amount (${goal.currency})", color = Color.White.copy(alpha = 0.7f), fontSize = 11.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (isVisible) goal.targetAmount else "••••", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Buttons (Height fixed at 50dp for touch targets)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = onDeposit,
                    modifier = Modifier.weight(1f).height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8BC34A)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Icon(Icons.Default.ArrowUpward, null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Deposit", fontWeight = FontWeight.Bold)
                }
                OutlinedButton(
                    onClick = onWithdraw,
                    modifier = Modifier.weight(1f).height(50.dp),
                    border = BorderStroke(1.dp, Color.White),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Icon(Icons.Default.ArrowDownward, null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Withdraw", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}


@Composable
fun TransactionListItem(item: TransactionItemState) {
    val isDeposit = item.type == TransactionType.DEPOSIT

    val brandGreen = Color(0xFF7CB342)
    val withdrawRed = Color(0xFFD32F2F)
    val accentColor = if (isDeposit) brandGreen else withdrawRed

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icon Circle
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(accentColor.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                // Use wallet_deposit and wallet_withdraw icons
                painter = painterResource(
                    id = if (isDeposit) android.R.drawable.ic_input_add else android.R.drawable.ic_delete),

                contentDescription = null,
                tint = accentColor,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        // Transaction Type and Source (Account)
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = if (isDeposit) "Deposit" else "Withdrawal",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
            Text(
                text = item.source, // This shows M-PESA number or Bank Account
                color = Color.Gray,
                fontSize = 12.sp
            )
        }

        // Amount and Date
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = "${item.currency} ${item.amount}",
                fontWeight = FontWeight.Bold,
                color = if (isDeposit) Color.Black else withdrawRed,
                fontSize = 14.sp
            )
            Text(
                text = item.date,
                color = Color.Gray,
                fontSize = 11.sp
            )
        }
    }
}

@Composable
fun TransactionFilterChip(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        color = if (isSelected) Color(0xFFF1F8E9) else Color.Transparent,
        border = if (isSelected) null else BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.5f))
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            color = if (isSelected) Color.Black else Color.Gray,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}






@Composable
fun GoalsScreen(
    viewModel: GoalsViewModel = hiltViewModel(),
    onNavigateToTransaction: (String, Boolean) -> Unit, // (GoalId, isDeposit)
    onAddGoal: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()

    GoalsContent(
        state = state,
        onAddGoal = onAddGoal,
        onToggleVisibility = viewModel::toggleVisibility,
        onFilterSelect = viewModel::onFilterSelected,
        // Pass the Goal ID and the Mode (true for Deposit, false for Withdraw)
        onDeposit = { goalId -> onNavigateToTransaction(goalId, true) },
        onWithdraw = { goalId -> onNavigateToTransaction(goalId, false) }
    )
}


@Preview(showBackground = true)
@Composable
fun PreviewGoals() {

    GoalsContent(
        state = GoalsUiState(),
        onAddGoal = {},
        onToggleVisibility = {},
        onFilterSelect = {},
        onDeposit = {},
        onWithdraw = {}
    )
}
