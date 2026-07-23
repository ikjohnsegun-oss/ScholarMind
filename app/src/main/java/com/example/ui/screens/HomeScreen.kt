package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.AdBannerView
import com.example.ui.components.AdMobAdUnitsShowcaseCard
import com.example.ui.components.AdMobNativeAdCard
import com.example.ui.theme.*

data class HomeModuleItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val bgTint: Color,
    val iconTint: Color,
    val targetScreen: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    userName: String,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onNavigate: (String) -> Unit
) {
    var selectedFilterCategory by remember { mutableStateOf("AI Assistant") }
    val categories = listOf("AI Assistant", "Scholarships", "Citations", "Templates", "Career Dev")

    val modules = listOf(
        HomeModuleItem("1", "Academic Writing", "Chapter 1-5 Guides", Icons.Default.Edit, TintBlueBg, TintBlueIcon, "academic_writing"),
        HomeModuleItem("2", "Research AI", "Ask Gemini AI", Icons.Default.Science, TintAmberBg, TintAmberIcon, "ai_research"),
        HomeModuleItem("3", "Scholarships", "Grants & Fellowships", Icons.Default.School, TintEmeraldBg, TintEmeraldIcon, "scholarships"),
        HomeModuleItem("4", "Citations", "APA 7 & Reference", Icons.Default.FormatQuote, TintPurpleBg, TintPurpleIcon, "citation_gen"),
        HomeModuleItem("5", "Templates", "Proposal & Forms", Icons.Default.FolderZip, TintOrangeBg, TintOrangeIcon, "templates"),
        HomeModuleItem("6", "Career Dev", "CV & Cover Letters", Icons.Default.Work, TintRoseBg, TintRoseIcon, "career"),
        HomeModuleItem("7", "AI Writing Assistant", "Paraphrase & Draft", Icons.Default.HistoryEdu, TintAmberBg, TintAmberIcon, "ai_writing"),
        HomeModuleItem("8", "Grammar Checker", "Academic Style", Icons.Default.Spellcheck, TintBlueBg, TintBlueIcon, "ai_writing"),
        HomeModuleItem("9", "Educational News", "Research & Grants", Icons.Default.Newspaper, TintEmeraldBg, TintEmeraldIcon, "news")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceSlate)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 88.dp)
    ) {
        // App Header Bar
        Surface(
            color = SurfaceCard,
            modifier = Modifier.fillMaxWidth(),
            tonalElevation = 1.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "ScholarMind",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryNavy,
                            letterSpacing = (-0.5).sp
                        )
                        Text(
                            text = "AI",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = AcademicGold
                        )
                    }
                    Text(
                        text = "Academic Excellence Powered by AI",
                        fontSize = 12.sp,
                        color = TextSlate400,
                        fontWeight = FontWeight.Medium
                    )
                }

                // Avatar Pill
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(PrimaryNavy.copy(alpha = 0.1f))
                        .clickable { onNavigate("settings") },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (userName.length >= 2) userName.take(2).uppercase() else "JD",
                        color = PrimaryNavy,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Search Card & Filter Categories Container
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(24.dp),
            color = SurfaceCard,
            border = androidx.compose.foundation.BorderStroke(1.dp, BorderSlate100),
            shadowElevation = 1.dp
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Search Input Box
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(SurfaceSlate)
                        .border(1.dp, BorderSlate200, RoundedCornerShape(16.dp))
                        .clickable { onNavigate("search") }
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = TextSlate400,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = if (searchQuery.isNotBlank()) searchQuery else "Search research topics, tools...",
                        fontSize = 14.sp,
                        color = if (searchQuery.isNotBlank()) TextPrimaryDark else TextSlate400,
                        maxLines = 1
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Category Chips Row
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(categories) { category ->
                        val isSelected = category == selectedFilterCategory
                        Surface(
                            onClick = {
                                selectedFilterCategory = category
                                when (category) {
                                    "AI Assistant" -> onNavigate("ai_research")
                                    "Scholarships" -> onNavigate("scholarships")
                                    "Citations" -> onNavigate("citation_gen")
                                    "Templates" -> onNavigate("templates")
                                    "Career Dev" -> onNavigate("career")
                                }
                            },
                            shape = CircleShape,
                            color = if (isSelected) PrimaryNavy else SurfaceCard,
                            border = if (isSelected) null else androidx.compose.foundation.BorderStroke(1.dp, BorderSlate200),
                            modifier = Modifier.height(36.dp)
                        ) {
                            Box(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = category,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (isSelected) Color.White else TextSlate700
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Grid of Vibrant Academic Module Cards
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Text(
                text = "Academic Tools & Services",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimaryDark,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            val modulePairs = modules.chunked(2)
            for (row in modulePairs) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    for (item in row) {
                        Surface(
                            onClick = { onNavigate(item.targetScreen) },
                            modifier = Modifier
                                .weight(1f)
                                .height(120.dp),
                            shape = RoundedCornerShape(24.dp),
                            color = SurfaceCard,
                            border = androidx.compose.foundation.BorderStroke(1.dp, BorderSlate100),
                            shadowElevation = 1.dp
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.SpaceBetween,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Surface(
                                    color = item.bgTint,
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.size(44.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = item.icon,
                                            contentDescription = item.title,
                                            tint = item.iconTint,
                                            modifier = Modifier.size(24.dp)
                                        )
                                    }
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = item.title,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp,
                                        color = TextPrimaryDark,
                                        maxLines = 1
                                    )
                                    Text(
                                        text = item.subtitle,
                                        fontSize = 10.sp,
                                        color = TextSlate500,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }
                    if (row.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Daily Tip Gradient Banner
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(24.dp),
            shadowElevation = 4.dp
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(PrimaryNavy, PrimaryNavyLight)
                        )
                    )
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "DAILY TIP",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White.copy(alpha = 0.8f),
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Always verify AI citations with original sources.",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Surface(
                        onClick = { onNavigate("citation_gen") },
                        shape = RoundedCornerShape(12.dp),
                        color = AcademicGold
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "GO",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        AdBannerView()

        AdMobNativeAdCard()

        AdMobAdUnitsShowcaseCard()
    }
}

