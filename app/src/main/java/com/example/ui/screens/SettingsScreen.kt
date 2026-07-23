package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.AdMobAdUnitsShowcaseCard
import com.example.ui.components.RewardedAdCard
import com.example.ui.theme.AcademicGold
import com.example.ui.theme.PrimaryNavy

@Composable
fun SettingsScreen(
    isDarkMode: Boolean,
    aiCredits: Int,
    onToggleDarkMode: (Boolean) -> Unit,
    onWatchAd: () -> Unit,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    var showDialogTitle by remember { mutableStateOf<String?>(null) }
    var showDialogText by remember { mutableStateOf<String?>(null) }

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
                Text(
                    text = "Settings & Preferences",
                    fontSize = 20.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                RewardedAdCard(credits = aiCredits, onWatchAd = onWatchAd)
            }

            item {
                AdMobAdUnitsShowcaseCard(onRewardEarned = onWatchAd)
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Appearance & Theme", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = PrimaryNavy)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Dark Theme Canvas", fontSize = 13.sp)
                            Switch(
                                checked = isDarkMode,
                                onCheckedChange = onToggleDarkMode,
                                colors = SwitchDefaults.colors(checkedThumbColor = AcademicGold)
                            )
                        }
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Legal & Information", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = PrimaryNavy)
                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    showDialogTitle = "Privacy Policy"
                                    showDialogText = "ScholarMind AI protects student data and adheres strictly to GDPR and FERPA regulations. No user research drafts or queries are stored on public servers or used to train public LLM models."
                                }
                                .padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Privacy Policy", fontSize = 13.sp)
                            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.outline)
                        }

                        HorizontalDivider()

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    showDialogTitle = "Terms of Service"
                                    showDialogText = "ScholarMind AI provides academic tools for educational guidance. Users remain responsible for confirming institutional policies regarding AI-assisted writing and research tools."
                                }
                                .padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Terms of Service", fontSize = 13.sp)
                            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.outline)
                        }

                        HorizontalDivider()

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    Toast.makeText(context, "Thank you for rating ScholarMind AI on Google Play!", Toast.LENGTH_SHORT).show()
                                }
                                .padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Rate App on Google Play", fontSize = 13.sp)
                            Icon(Icons.Default.Star, contentDescription = null, tint = AcademicGold)
                        }
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Developer Icon",
                                tint = PrimaryNavy,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "About the Developer",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = PrimaryNavy,
                                fontFamily = FontFamily.Serif
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Surface(
                                shape = CircleShape,
                                border = androidx.compose.foundation.BorderStroke(2.dp, AcademicGold),
                                shadowElevation = 4.dp,
                                modifier = Modifier.size(84.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.developer_photo),
                                    contentDescription = "John Segun Ikuseru - Developer",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(84.dp)
                                        .clip(CircleShape)
                                )
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            Column {
                                Text(
                                    text = "John Segun Ikuseru",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 17.sp,
                                    color = PrimaryNavy
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "Researcher & Tech Innovator",
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Surface(
                                    color = PrimaryNavy.copy(alpha = 0.1f),
                                    shape = RoundedCornerShape(4.dp),
                                    modifier = Modifier.padding(top = 4.dp)
                                ) {
                                    Text(
                                        text = "Creator of ScholarMind AI",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = PrimaryNavy,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "John Segun Ikuseru is a researcher, academic content creator, and technology enthusiast with a passion for making education more accessible through innovation. With a background in political science and experience in academic research and writing, John created ScholarMind AI to help students, researchers, lecturers, and professionals overcome the challenges of academic work.",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 18.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "His vision is to bridge the gap between education and technology by providing reliable resources for research, academic writing, scholarship opportunities, AI-powered learning, and career development—all in one easy-to-use platform.",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 18.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Through ScholarMind AI, he is committed to empowering learners with practical knowledge, modern digital tools, and trusted educational resources that promote academic excellence and lifelong learning.",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 18.sp
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        HorizontalDivider()
                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Mission",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = PrimaryNavy
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "To empower students and researchers worldwide by providing innovative, reliable, and accessible academic resources powered by technology.",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 17.sp
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Vision",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = PrimaryNavy
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "To become a leading global educational platform that transforms learning, research, and academic success through artificial intelligence and digital innovation.",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 17.sp
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        Surface(
                            color = AcademicGold.copy(alpha = 0.15f),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Thank you for choosing ScholarMind AI. Together, let's research smarter, learn faster, and achieve more.",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(10.dp),
                                lineHeight = 17.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Developed with ❤️ by John Segun Ikuseru",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryNavy,
                            modifier = Modifier.align(Alignment.CenterHorizontally)
                        )
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = PrimaryNavy)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("ScholarMind AI v2.4.0", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 14.sp)
                        Text("Built for Google Play & AI Studio Platform", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                    }
                }
            }
        }
    }

    if (showDialogTitle != null) {
        AlertDialog(
            onDismissRequest = { showDialogTitle = null },
            title = { Text(showDialogTitle!!, fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold) },
            text = { Text(showDialogText ?: "", fontSize = 13.sp) },
            confirmButton = {
                Button(onClick = { showDialogTitle = null }) {
                    Text("OK")
                }
            }
        )
    }
}
