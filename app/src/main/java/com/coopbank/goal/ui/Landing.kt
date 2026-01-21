package com.coopbank.goal.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.coopbank.goal.R

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.coopbank.goal.ui.home.HomeScreen


// --- Theme Colors ---
val BrandGreen = Color(0xFF76C043)
val DarkHeaderGreen = Color(0xFF003322)
val LightGreyBackground = Color(0xFFF7F7F7)

// --- Navigation Setup ---





@Composable
fun SavingsApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {

        composable("home") {
             HomeScreen(navController)
        }

        composable("create_goal") {
            CreateGoalScreen(navController)
        }

        // Dashboard with Goal Cards
        composable("goal_list") {
            GoalsScreen(
                onNavigateToTransaction = { goalId, isDeposit ->
                    // Navigates to the shared screen with arguments
                    navController.navigate("goal_transaction/$goalId/$isDeposit")
                },
                onAddGoal = {
                    navController.navigate("create_goal")
                }
            )
        }

        // NEW: Shared Transaction Screen (Deposit / Withdraw)
        composable(
            route = "goal_transaction/{goalId}/{isDeposit}",
            arguments = listOf(
                navArgument("goalId") { type = NavType.StringType },
                navArgument("isDeposit") { type = NavType.BoolType }
            )
        ) { backStackEntry ->
            // Extract the arguments
            val isDeposit = backStackEntry.arguments?.getBoolean("isDeposit") ?: true

            // Call the screen we built in previous steps
            GoalTransactionScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
/*

//
//@Composable
//fun SavingsApp() {
//    val navController = rememberNavController()
//    NavHost(navController = navController, startDestination = "home") {
//        composable("home") { HomeScreenn(navController) }
//        composable("create_goal") { CreateGoalScreen(navController) }
//        composable("goal_list") { GoalsScreen(navController) }
//
//
//
//      //  composable("goal_list") { MyGoalsScreen(navController) }
//    }
//}




// ---  SMALL INFO CARD COMPONENT ---
@Composable
fun SmallInfoCard(modifier: Modifier, title: String, subtitle: String, color: Color, imageRes: Int?) {
    Card(
        modifier = modifier.height(110.dp),
        colors = CardDefaults.cardColors(containerColor = color),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp).fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, color = BrandGreen, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Text(subtitle, color = Color.White, fontSize = 10.sp, lineHeight = 12.sp)
            }

            if (imageRes != null) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = null,
                    modifier = Modifier.size(50.dp)
                )
            }
        }
    }
}





@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewHomeScreen() {
    val navController = rememberNavController()

    MaterialTheme {

        CreateGoalScreen(navController = navController)
    }
}*/
