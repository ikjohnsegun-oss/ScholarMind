package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AcademicChapterGuide
import com.example.data.repository.AcademicRepository
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.PrimaryNavy

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AcademicWritingScreen(
    onNavigateBack: () -> Unit
) {
    val guides = remember { AcademicRepository.getAcademicChapterGuides() }
    var selectedChapterIndex by remember { mutableIntStateOf(0) }
    var selectedTab by remember { mutableStateOf("Explanation") }
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current

    val currentChapter = guides[selectedChapterIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(bottom = 70.dp)
    ) {
        // Header
        Surface(color = PrimaryNavy, modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                    Text(
                        text = "Academic Writing Guide",
                        fontSize = 20.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                Text(
                    text = "Master Chapter 1 to Chapter 5 thesis & dissertation writing",
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.8f),
                    modifier = Modifier.padding(start = 48.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Chapter Chips
                ScrollableTabRow(
                    selectedTabIndex = selectedChapterIndex,
                    containerColor = Color.Transparent,
                    contentColor = AcademicGold,
                    edgePadding = 0.dp
                ) {
                    guides.forEachIndexed { index, chapter ->
                        Tab(
                            selected = selectedChapterIndex == index,
                            onClick = { selectedChapterIndex = index },
                            text = {
                                Text(
                                    "Ch. ${chapter.chapterNumber}",
                                    fontWeight = if (selectedChapterIndex == index) FontWeight.Bold else FontWeight.Normal,
                                    color = if (selectedChapterIndex == index) AcademicGold else Color.White
                                )
                            }
                        )
                    }
                }
            }
        }

        // Chapter Overview Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = currentChapter.chapterTitle,
                    fontSize = 18.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryNavy
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = currentChapter.overview,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Section Tabs
        TabRow(
            selectedTabIndex = when (selectedTab) {
                "Explanation" -> 0
                "Examples" -> 1
                "Templates" -> 2
                "Mistakes" -> 3
                else -> 4
            },
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
        ) {
            listOf("Explanation", "Examples", "Templates", "Mistakes", "Tips").forEach { tabName ->
                Tab(
                    selected = selectedTab == tabName,
                    onClick = { selectedTab = tabName },
                    text = { Text(tabName, fontSize = 11.sp, fontWeight = FontWeight.Bold) }
                )
            }
        }

        // Sections List
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(currentChapter.sections) { sec ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = sec.sectionTitle,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = PrimaryNavy
                            )
                            IconButton(onClick = {
                                val textToCopy = when (selectedTab) {
                                    "Explanation" -> sec.explanation
                                    "Examples" -> sec.example
                                    "Templates" -> sec.template
                                    "Mistakes" -> sec.commonMistakes.joinToString("\n")
                                    else -> sec.tips.joinToString("\n")
                                }
                                clipboardManager.setText(AnnotatedString(textToCopy))
                                Toast.makeText(context, "Copied $selectedTab", Toast.LENGTH_SHORT).show()
                            }) {
                                Icon(Icons.Default.ContentCopy, contentDescription = "Copy", modifier = Modifier.size(18.dp))
                            }
                        }

                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                        when (selectedTab) {
                            "Explanation" -> {
                                Text(sec.explanation, fontSize = 13.sp, lineHeight = 20.sp)
                            }
                            "Examples" -> {
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.5f),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = sec.example,
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily.Monospace,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                            "Templates" -> {
                                Surface(
                                    color = PrimaryNavy.copy(alpha = 0.05f),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = sec.template,
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily.Monospace,
                                        modifier = Modifier.padding(12.dp),
                                        color = PrimaryNavy
                                    )
                                }
                            }
                            "Mistakes" -> {
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    sec.commonMistakes.forEach { err ->
                                        Row(verticalAlignment = Alignment.Top) {
                                            Icon(Icons.Default.Cancel, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(err, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)
                                        }
                                    }
                                }
                            }
                            "Tips" -> {
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    sec.tips.forEach { tip ->
                                        Row(verticalAlignment = Alignment.Top) {
                                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = AcademicGold, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(tip, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
