package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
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
import com.example.data.repository.AcademicRepository
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.PrimaryNavy

@Composable
fun CitationGeneratorScreen(
    onSaveCitation: (String, String, String, String, String, String, String, String) -> Unit
) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current

    val itemTypes = listOf("Book", "Journal Article", "Website", "Government Report", "Newspaper", "Conference Paper", "Thesis")
    var selectedType by remember { mutableStateOf("Journal Article") }

    var authors by remember { mutableStateOf("Smith, J. A., & Davis, R. M.") }
    var year by remember { mutableStateOf("2024") }
    var title by remember { mutableStateOf("Generative Artificial Intelligence in Higher Education") }
    var sourcePublisher by remember { mutableStateOf("Journal of Academic Technology") }
    var volumeIssue by remember { mutableStateOf("15(2)") }
    var pages by remember { mutableStateOf("104-120") }
    var urlDoi by remember { mutableStateOf("https://doi.org/10.1016/j.jatech.2024.012") }

    val (inText, fullReference) = remember(selectedType, authors, year, title, sourcePublisher, volumeIssue, pages, urlDoi) {
        AcademicRepository.generateApaCitation(selectedType, authors, year, title, sourcePublisher, volumeIssue, pages, urlDoi)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(bottom = 70.dp)
    ) {
        // Top Banner
        Surface(color = PrimaryNavy, modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.FormatQuote, contentDescription = null, tint = AcademicGold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "APA 7 Citation Generator",
                        fontSize = 20.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                Text(
                    text = "Generate precise in-text & reference list citations instantly",
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.8f)
                )

                Spacer(modifier = Modifier.height(12.dp))

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(itemTypes) { type ->
                        FilterChip(
                            selected = selectedType == type,
                            onClick = { selectedType = type },
                            label = { Text(type, fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = AcademicGold,
                                selectedLabelColor = Color.Black,
                                containerColor = Color.White.copy(alpha = 0.15f),
                                labelColor = Color.White
                            )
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
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Source Details", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = PrimaryNavy)
                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedTextField(
                            value = authors,
                            onValueChange = { authors = it },
                            label = { Text("Authors (e.g., Smith, J. A., & Davis, R. M.)") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = year,
                                onValueChange = { year = it },
                                label = { Text("Year") },
                                modifier = Modifier.weight(1f),
                                singleLine = true
                            )
                            OutlinedTextField(
                                value = volumeIssue,
                                onValueChange = { volumeIssue = it },
                                label = { Text("Vol/Issue") },
                                modifier = Modifier.weight(1f),
                                singleLine = true
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = title,
                            onValueChange = { title = it },
                            label = { Text("Title of Work") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = sourcePublisher,
                            onValueChange = { sourcePublisher = it },
                            label = { Text("Journal / Publisher / Website Name") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = pages,
                                onValueChange = { pages = it },
                                label = { Text("Pages") },
                                modifier = Modifier.weight(1f),
                                singleLine = true
                            )
                            OutlinedTextField(
                                value = urlDoi,
                                onValueChange = { urlDoi = it },
                                label = { Text("URL / DOI") },
                                modifier = Modifier.weight(2f),
                                singleLine = true
                            )
                        }
                    }
                }
            }

            // Output Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = PrimaryNavy),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Generated APA 7 Citation", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = AcademicGold)
                            IconButton(onClick = {
                                onSaveCitation(selectedType, authors, year, title, sourcePublisher, volumeIssue, pages, urlDoi)
                                Toast.makeText(context, "Saved to Citation Manager", Toast.LENGTH_SHORT).show()
                            }) {
                                Icon(Icons.Default.Bookmark, contentDescription = "Save", tint = Color.White)
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text("In-Text Citation:", fontSize = 11.sp, color = Color.White.copy(alpha = 0.7f))
                        Surface(
                            color = Color.White.copy(alpha = 0.15f),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(inText, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                                IconButton(onClick = {
                                    clipboardManager.setText(AnnotatedString(inText))
                                    Toast.makeText(context, "Copied in-text citation", Toast.LENGTH_SHORT).show()
                                }, modifier = Modifier.size(24.dp)) {
                                    Icon(Icons.Default.ContentCopy, contentDescription = "Copy", tint = Color.White)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text("Reference List Entry:", fontSize = 11.sp, color = Color.White.copy(alpha = 0.7f))
                        Surface(
                            color = Color.White.copy(alpha = 0.15f),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    fullReference,
                                    color = Color.White,
                                    fontSize = 12.sp,
                                    lineHeight = 18.sp,
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(onClick = {
                                    clipboardManager.setText(AnnotatedString(fullReference))
                                    Toast.makeText(context, "Copied reference list entry", Toast.LENGTH_SHORT).show()
                                }, modifier = Modifier.size(24.dp)) {
                                    Icon(Icons.Default.ContentCopy, contentDescription = "Copy", tint = Color.White)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
