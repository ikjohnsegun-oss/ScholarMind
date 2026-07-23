package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.repository.AcademicRepository
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.PrimaryNavy

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    searchQuery: String,
    onQueryChange: (String) -> Unit,
    onNavigateBack: () -> Unit,
    onNavigate: (String) -> Unit
) {
    val scholarships = remember { AcademicRepository.getSampleScholarships() }
    val templates = remember { AcademicRepository.getResearchTemplates() }

    val matchedScholarships = remember(searchQuery) {
        if (searchQuery.isBlank()) emptyList()
        else scholarships.filter { it.title.contains(searchQuery, true) || it.country.contains(searchQuery, true) }
    }

    val matchedTemplates = remember(searchQuery) {
        if (searchQuery.isBlank()) emptyList()
        else templates.filter { it.title.contains(searchQuery, true) || it.category.contains(searchQuery, true) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Surface(color = PrimaryNavy, modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onNavigateBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                }
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onQueryChange,
                    placeholder = { Text("Search articles, scholarships, templates...", fontSize = 13.sp) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (searchQuery.isBlank()) {
                item {
                    Text(
                        "Start typing to search globally across all Academic Modules, Scholarships, AI Tools, and Templates.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 13.sp
                    )
                }
            } else {
                item {
                    Text("Matching Scholarships (${matchedScholarships.size})", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = PrimaryNavy)
                }
                items(matchedScholarships) { sch ->
                    Card(
                        onClick = { onNavigate("scholarships") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(sch.title, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text("${sch.country} • ${sch.university}", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Matching Templates (${matchedTemplates.size})", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = PrimaryNavy)
                }
                items(matchedTemplates) { tmpl ->
                    Card(
                        onClick = { onNavigate("templates") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(tmpl.title, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text(tmpl.category, fontSize = 11.sp, color = AcademicGold)
                        }
                    }
                }
            }
        }
    }
}
