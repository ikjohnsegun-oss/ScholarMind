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
import com.example.data.local.BookmarkEntity
import com.example.data.local.CitationEntity
import com.example.data.local.DraftEntity
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.PrimaryNavy

@Composable
fun BookmarksScreen(
    bookmarks: List<BookmarkEntity>,
    citations: List<CitationEntity>,
    drafts: List<DraftEntity>
) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    var selectedTab by remember { mutableStateOf("Citations") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(bottom = 70.dp)
    ) {
        Surface(color = PrimaryNavy, modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Bookmark, contentDescription = null, tint = AcademicGold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Saved Research & Citations",
                        fontSize = 20.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                Text(
                    text = "Offline accessible citations, bookmarked grants & research drafts",
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.8f)
                )

                Spacer(modifier = Modifier.height(12.dp))

                TabRow(
                    selectedTabIndex = when (selectedTab) {
                        "Citations" -> 0
                        "Bookmarks" -> 1
                        else -> 2
                    },
                    containerColor = Color.Transparent,
                    contentColor = AcademicGold
                ) {
                    listOf("Citations", "Bookmarks", "Saved Drafts").forEach { tab ->
                        Tab(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            text = { Text(tab, fontSize = 12.sp, color = Color.White) }
                        )
                    }
                }
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (selectedTab) {
                "Citations" -> {
                    if (citations.isEmpty()) {
                        item {
                            Text("No saved citations yet. Use the APA 7 Citation Generator to save references.", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    } else {
                        items(citations) { cit ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(cit.itemType, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = PrimaryNavy)
                                        IconButton(onClick = {
                                            clipboardManager.setText(AnnotatedString(cit.referenceCitation))
                                            Toast.makeText(context, "Copied Reference", Toast.LENGTH_SHORT).show()
                                        }) {
                                            Icon(Icons.Default.ContentCopy, contentDescription = "Copy")
                                        }
                                    }
                                    Text("In-Text: ${cit.inTextCitation}", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(cit.referenceCitation, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
                "Bookmarks" -> {
                    if (bookmarks.isEmpty()) {
                        item {
                            Text("No bookmarked items yet. Bookmark scholarships or templates for quick access.", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    } else {
                        items(bookmarks) { bkm ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(bkm.title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                    Text(bkm.subtitle, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
                "Saved Drafts" -> {
                    if (drafts.isEmpty()) {
                        item {
                            Text("No saved drafts yet. Write and save drafts in the AI Writing Assistant.", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    } else {
                        items(drafts) { drf ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(drf.title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = PrimaryNavy)
                                        Text("${drf.wordCount} Words", fontSize = 11.sp, color = AcademicGold)
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(drf.content, maxLines = 3, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
