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
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.PrimaryNavy

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CareerDevelopmentScreen() {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    var selectedTab by remember { mutableStateOf("CV Builder") }

    val cvTemplate = """
CURRICULUM VITAE (ACADEMIC FORMAT)
Dr./Mr./Ms. [Full Name]
Department of [Field], [University]
Email: [Email] | ORCID ID: 0000-0000-0000-0000

1. EDUCATION
- Ph.D. in [Field], [University], [Year]
- M.Sc. in [Field], [University], [Year]

2. RESEARCH INTERESTS
- Primary: Artificial Intelligence in Pedagogy, Quantitative Survey Design
- Secondary: Higher Education Policy & Ethics

3. PEER-REVIEWED PUBLICATIONS
- Smith, A., et al. (2025). Digital Literacy in Post-Secondary Education. Journal of Learning, 12(3), 45-60.

4. GRANTS & FELLOWSHIPS
- International Research Grant ($25,000) - 2026
    """.trimIndent()

    val coverLetterTemplate = """
DEAR SELECTION COMMITTEE,

I am writing to express my enthusiastic interest in the [Position/Fellowship Name] at [Institution Name]. With a Ph.D. in [Field] and 5+ years of empirical research experience in [Specialization], I am eager to contribute to your research initiatives.

My primary research focuses on [Key Subject], as evidenced by my recent publications in [Journal Name]. At [Current University], I spearheaded a grant-funded project investigating [Project Outcome].

Thank you for your time and consideration.

Sincerely,
[Your Name]
    """.trimIndent()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(bottom = 70.dp)
    ) {
        Surface(color = PrimaryNavy, modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Work, contentDescription = null, tint = AcademicGold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Career & Academic Development",
                        fontSize = 20.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                Text(
                    text = "Academic CV builder, cover letters, interview Qs & remote job opportunities",
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.8f)
                )

                Spacer(modifier = Modifier.height(12.dp))

                TabRow(
                    selectedTabIndex = when (selectedTab) {
                        "CV Builder" -> 0
                        "Cover Letter" -> 1
                        "Interview Qs" -> 2
                        else -> 3
                    },
                    containerColor = Color.Transparent,
                    contentColor = AcademicGold
                ) {
                    listOf("CV Builder", "Cover Letter", "Interview Qs", "Remote Jobs").forEach { tab ->
                        Tab(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            text = { Text(tab, fontSize = 11.sp, color = Color.White) }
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
                "CV Builder" -> {
                    item {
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
                                    Text("Academic CV Structure", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = PrimaryNavy)
                                    IconButton(onClick = {
                                        clipboardManager.setText(AnnotatedString(cvTemplate))
                                        Toast.makeText(context, "Copied CV Template", Toast.LENGTH_SHORT).show()
                                    }) {
                                        Icon(Icons.Default.ContentCopy, contentDescription = "Copy")
                                    }
                                }
                                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                                Text(cvTemplate, fontFamily = FontFamily.Monospace, fontSize = 11.sp)
                            }
                        }
                    }
                }
                "Cover Letter" -> {
                    item {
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
                                    Text("Academic Cover Letter Template", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = PrimaryNavy)
                                    IconButton(onClick = {
                                        clipboardManager.setText(AnnotatedString(coverLetterTemplate))
                                        Toast.makeText(context, "Copied Cover Letter", Toast.LENGTH_SHORT).show()
                                    }) {
                                        Icon(Icons.Default.ContentCopy, contentDescription = "Copy")
                                    }
                                }
                                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                                Text(coverLetterTemplate, fontFamily = FontFamily.Monospace, fontSize = 11.sp)
                            }
                        }
                    }
                }
                "Interview Qs" -> {
                    items(listOf(
                        "1. How do you integrate recent literature into your teaching philosophy?",
                        "2. Walk us through your most significant peer-reviewed publication and its methodological rigor.",
                        "3. How do you secure grant funding for large-scale empirical projects?",
                        "4. How do you address academic integrity concerns regarding AI drafting in student assignments?"
                    )) { q ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest)
                        ) {
                            Text(q, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, modifier = Modifier.padding(16.dp))
                        }
                    }
                }
                "Remote Jobs" -> {
                    items(listOf(
                        Pair("Postdoctoral Fellow in Educational AI", "Global Remote • $65,000/yr"),
                        Pair("Academic Editor & Methodological Reviewer", "Part-Time Remote • $40/hr"),
                        Pair("Quantitative Data Analyst (SPSS/R)", "Contract Remote • $55/hr")
                    )) { job ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(job.first, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                    Text(job.second, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Button(onClick = {
                                    Toast.makeText(context, "Redirecting to Job Portal...", Toast.LENGTH_SHORT).show()
                                }, colors = ButtonDefaults.buttonColors(containerColor = PrimaryNavy)) {
                                    Text("Apply", fontSize = 11.sp)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
