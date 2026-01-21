/*
package com.coopbank.goal.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.navigation.compose.rememberNavController
import com.coopbank.goal.R
import com.coopbank.goal.data.InfoCardItem





val infoCards = listOf(
    InfoCardItem(
        title = "Learn about Savings",
        subtitle = "Discover the world with our new savings, one step towards your goal",
        color = Color(0xFF1B3D0A),
        imageRes = R.drawable.bag
    ),
    InfoCardItem(
        title = "What...",
        subtitle = "Answers...",
        color = Color(0xFF002B36),
        imageRes = null
    ),
    InfoCardItem(
        title = "More Goals",
        subtitle = "Plan ahead smartly",
        color = Color(0xFF0A2F51),
        imageRes = R.drawable.bag
    )
)



// ---  HOME SCREEN ---

@Composable
fun HomeScreenn(navController: NavHostController) {

    // Make status bar green with white icons
    SetStatusBarColor(color = DarkHeaderGreen, darkIcons = false)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Header (Remains the same as previous)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(DarkHeaderGreen)
                .padding(20.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(60.dp).clip(CircleShape).background(Color.Gray),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Person, contentDescription = null, tint = Color.White, modifier = Modifier.size(40.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("Hello There!", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text("It's a good day to save", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
                }
            }
        }

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                "Start Saving Towards Your Goals",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(vertical = 12.dp)
            )

            // --- MAIN GOAL SAVINGS CARD WITH VAULT IMAGE ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clickable { navController.navigate("create_goal") },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = BrandGreen)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Column(modifier = Modifier.padding(16.dp).align(Alignment.CenterStart)) {
                        Text("Goal Savings", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text("Turn your goals into\nsavings!", color = Color.White.copy(alpha = 0.9f))
                    }

                    // The correct Vault Image
                    Image(
                        painter = painterResource(id = R.drawable.vault),
                        contentDescription = null,
                        modifier = Modifier
                            .size(150.dp)
                            .align(Alignment.BottomEnd)
                            .offset(x = 10.dp, y = 10.dp), // Adjusting position to match layout
                        contentScale = ContentScale.Fit
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // --- LOWER CARDS WITH ABSTRACT SHAPE IMAGE ---
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 4.dp)
            ) {
                items(infoCards) { item ->
                    SmallInfoCard(
                        modifier = Modifier.width(220.dp), // 👈 important for LazyRow
                        title = item.title,
                        subtitle = item.subtitle,
                        color = item.color,
                        imageRes = item.imageRes
                    )
                }
            }

        }
    }
}

// --- UPDATED SMALL INFO CARD COMPONENT ---
@Composable
fun SmallInfoCardd(modifier: Modifier, title: String, subtitle: String, color: Color, imageRes: Int?) {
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
fun PreviewHomeScreenn() {
    // We pass a dummy controller because the preview doesn't actually navigate
    val navController = rememberNavController()

    MaterialTheme {
        HomeScreenn(navController = navController)
    }
}












*/
