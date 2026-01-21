/*
package com.coopbank.goal.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.coopbank.goal.data.SavingsGoal
import com.coopbank.goal.data.Transaction
import com.coopbank.goal.viewmodel.MyGoalsViewModel

@Composable
fun MyGoalsScreen(
    navController: NavHostController,
    viewModel: MyGoalsViewModel = hiltViewModel()
) {
    // Make status bar green with white icons
    SetStatusBarColor(color = DarkHeaderGreen, darkIcons = false)

    val goals by viewModel.goals.collectAsState()

    // Mock Data
   */
/* val goals = listOf(
        SavingsGoal("Dubai Trip", 900.0, 10000.0, 0.09f),
        SavingsGoal("New Car", 5000.0, 25000.0, 0.20f)
    )*//*


    val transactions = listOf(
        Transaction("Deposit", "MPESA 0712345678", "KES 600.00", "24 Sep 2025", true),
        Transaction("Withdrawal", "MPESA 0712345678", "KES 200.00", "12 Oct 2025", false),
        Transaction("Deposit", "Ac 01234567890412", "KES 500.00", "24 Sep 2025", true)
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFBFBFB))
    ) {
        // 1. Header Section
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .background(DarkHeaderGreen)
                    .padding(20.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(50.dp).clip(CircleShape).background(Color.Gray),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Person, contentDescription = null, tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text("Hello There!", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text("It's a good day to save", color = Color.White.copy(0.7f), fontSize = 12.sp)
                    }
                }
            }
        }

        // 2. My Goals Header + LazyRow for Cards
        item {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("My Goals", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DarkHeaderGreen)
                TextButton(onClick = { navController.navigate("create_goal") }) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Add, contentDescription = null, tint = BrandGreen, modifier = Modifier.size(18.dp))
                        Text("Add a Goal", color = BrandGreen, fontWeight = FontWeight.Bold)
                    }
                }
            }

            // LazyRow for Goal Cards
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(goals) { goal ->
                    GoalCard(goal)
                }
            }
        }

        // 3. Transaction History Section
        item {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Transaction History", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DarkHeaderGreen)
                Text("View all", color = BrandGreen, fontSize = 14.sp)
            }

            // Filter Chips Row
            Row(
                modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChipItem("All", isSelected = true)
                FilterChipItem("Deposits", isSelected = false)
                FilterChipItem("Withdrawals", isSelected = false)
            }
        }

        // 4. Transaction List (Inside a single Card to match UI)
        item {
            Card(
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(8.dp)) {
                    transactions.forEach { tx ->
                        TransactionItem(tx)
                    }
                }
            }
        }
    }
}

@Composable
fun GoalCard(goal: SavingsGoal) {
    Card(
        modifier = Modifier.width(320.dp).height(240.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color(0xFF4CAF50), Color(0xFF1B3D0A))))
                .padding(16.dp)
        ) {
            Column {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(goal.name, color = Color.White.copy(0.8f), fontSize = 14.sp)
                    Icon(Icons.Default.MoreVert, contentDescription = null, tint = Color.White)
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("${goal.currentBalance}0", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Text(" KES", color = Color.White, fontSize = 16.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    //Icon(painterResource(id = R.drawable.ic_eye_hide), contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Progress Bar
                LinearProgressIndicator(
                    progress = goal.progress,
                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(CircleShape),
                    color = Color.White,
                    trackColor = Color.White.copy(0.3f)
                )
                Text("${String.format("%.2f", goal.progress * 100)} %", color = Color.White, fontSize = 10.sp, modifier = Modifier.align(Alignment.End))

                Spacer(modifier = Modifier.height(8.dp))
                Text("Target Amount (KES)  ${goal.targetAmount}0", color = Color.White, fontSize = 12.sp)

                Spacer(modifier = Modifier.height(16.dp))

                // Buttons
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = {},
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8BC34A)),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(Icons.Default.KeyboardArrowUp, contentDescription = null)
                        Text("Deposit")
                    }
                    OutlinedButton(
                        onClick = {},
                        modifier = Modifier.weight(1f),
                        border = BorderStroke(1.dp, Color.White),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(Icons.Default.KeyboardArrowDown, contentDescription = null, tint = Color.White)
                        Text("Withdraw", color = Color.White)
                    }
                }
            }
        }
    }
}




@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewMygoalScreen() {
    // We pass a dummy controller because the preview doesn't actually navigate
    val navController = rememberNavController()

    MaterialTheme {
        //HomeScreen(navController = navController)

        MyGoalsScreen(navController = navController)
    }
}*/
