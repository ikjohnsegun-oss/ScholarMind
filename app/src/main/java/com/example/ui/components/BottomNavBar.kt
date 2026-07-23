package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun BottomNavBar(
    currentScreen: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding(),
        color = SurfaceCard,
        tonalElevation = 0.dp,
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderSlate100)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Home
            val isHome = currentScreen == "home"
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable { onNavigate("home") }
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Home",
                    tint = if (isHome) PrimaryNavy else TextSlate400,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = "Home",
                    fontSize = 10.sp,
                    fontWeight = if (isHome) FontWeight.Bold else FontWeight.Medium,
                    color = if (isHome) PrimaryNavy else TextSlate400
                )
            }

            // AI Chat
            val isAiChat = currentScreen == "ai_research"
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable { onNavigate("ai_research") }
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.SmartToy,
                    contentDescription = "AI Chat",
                    tint = if (isAiChat) PrimaryNavy else TextSlate400,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = "AI Chat",
                    fontSize = 10.sp,
                    fontWeight = if (isAiChat) FontWeight.Bold else FontWeight.Medium,
                    color = if (isAiChat) PrimaryNavy else TextSlate400
                )
            }

            // Center Vibrant FAB Spark
            Box(
                modifier = Modifier
                    .offset(y = (-12).dp)
                    .size(52.dp)
                    .shadow(8.dp, CircleShape)
                    .clip(CircleShape)
                    .background(PrimaryNavy)
                    .border(3.dp, SurfaceSlate, CircleShape)
                    .clickable { onNavigate("ai_writing") },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = "Quick AI Action",
                    tint = AcademicGold,
                    modifier = Modifier.size(24.dp)
                )
            }

            // Saved / Bookmarks
            val isSaved = currentScreen == "bookmarks"
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable { onNavigate("bookmarks") }
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Bookmark,
                    contentDescription = "Saved",
                    tint = if (isSaved) PrimaryNavy else TextSlate400,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = "Saved",
                    fontSize = 10.sp,
                    fontWeight = if (isSaved) FontWeight.Bold else FontWeight.Medium,
                    color = if (isSaved) PrimaryNavy else TextSlate400
                )
            }

            // Settings
            val isSettings = currentScreen == "settings"
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clip(CircleShape)
                    .clickable { onNavigate("settings") }
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Settings",
                    tint = if (isSettings) PrimaryNavy else TextSlate400,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = "Settings",
                    fontSize = 10.sp,
                    fontWeight = if (isSettings) FontWeight.Bold else FontWeight.Medium,
                    color = if (isSettings) PrimaryNavy else TextSlate400
                )
            }
        }
    }
}
