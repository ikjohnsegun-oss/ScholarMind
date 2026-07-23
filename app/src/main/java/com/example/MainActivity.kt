package com.example

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.BottomNavBar
import com.example.ui.components.TopBar
import com.example.ui.screens.*
import com.example.ui.theme.ScholarMindTheme
import com.example.ui.viewmodel.MainViewModel

import com.example.ui.components.AdManager

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        AdManager.initialize(this)

        setContent {
            val viewModel: MainViewModel = viewModel()
            val isDarkMode by viewModel.isDarkMode.collectAsStateWithLifecycle()
            val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
            val userProfile by viewModel.userProfile.collectAsStateWithLifecycle()
            val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
            val aiResearchState by viewModel.aiResearchState.collectAsStateWithLifecycle()
            val aiWritingState by viewModel.aiWritingState.collectAsStateWithLifecycle()
            val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()
            val citations by viewModel.savedCitations.collectAsStateWithLifecycle()
            val drafts by viewModel.savedDrafts.collectAsStateWithLifecycle()
            val aiCredits by viewModel.aiCredits.collectAsStateWithLifecycle()

            val context = LocalContext.current

            ScholarMindTheme(darkTheme = isDarkMode) {
                val showBottomNav = currentScreen in listOf("home", "ai_research", "scholarships", "ai_writing", "bookmarks")
                val showTopBar = currentScreen !in listOf("splash", "auth")

                Scaffold(
                    topBar = {
                        if (showTopBar) {
                            TopBar(
                                title = "ScholarMind AI",
                                profileImage = userProfile.profileImage,
                                isDarkMode = isDarkMode,
                                onToggleDarkMode = { viewModel.toggleDarkMode(!isDarkMode) },
                                onMenuClick = { viewModel.navigateTo("settings") },
                                onSearchClick = { viewModel.navigateTo("search") },
                                onProfileClick = { viewModel.navigateTo("settings") }
                            )
                        }
                    },
                    bottomBar = {
                        if (showBottomNav) {
                            BottomNavBar(
                                currentScreen = currentScreen,
                                onNavigate = { viewModel.navigateTo(it) }
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        AnimatedContent(
                            targetState = currentScreen,
                            transitionSpec = { fadeIn() togetherWith fadeOut() },
                            label = "ScreenTransition"
                        ) { screen ->
                            when (screen) {
                                "splash" -> SplashScreen(
                                    onGetStarted = { viewModel.navigateTo("auth") }
                                )
                                "auth" -> AuthScreen(
                                    onGoogleSignIn = {
                                        viewModel.loginWithEmail("dr.taylor@scholar.edu")
                                        Toast.makeText(context, "Signed in with Google", Toast.LENGTH_SHORT).show()
                                    },
                                    onEmailSignIn = { email ->
                                        viewModel.loginWithEmail(email)
                                        Toast.makeText(context, "Signed in as $email", Toast.LENGTH_SHORT).show()
                                    },
                                    onGuestLogin = {
                                        viewModel.loginAsGuest()
                                        Toast.makeText(context, "Continuing as Guest Scholar", Toast.LENGTH_SHORT).show()
                                    }
                                )
                                "home" -> HomeScreen(
                                    userName = userProfile.name,
                                    searchQuery = searchQuery,
                                    onSearchQueryChange = { viewModel.updateSearchQuery(it) },
                                    onNavigate = { viewModel.navigateTo(it) }
                                )
                                "ai_research" -> AiResearchScreen(
                                    uiState = aiResearchState,
                                    onQueryChange = { viewModel.setAiResearchQuery(it) },
                                    onCategoryChange = { viewModel.setAiResearchCategory(it) },
                                    onSendPrompt = { viewModel.sendResearchPrompt(it) },
                                    onSaveToDrafts = { text ->
                                        viewModel.updateDraftText(text)
                                        viewModel.saveCurrentDraft()
                                    }
                                )
                                "academic_writing" -> AcademicWritingScreen(
                                    onNavigateBack = { viewModel.navigateTo("home") }
                                )
                                "citation_gen" -> CitationGeneratorScreen(
                                    onSaveCitation = { type, aut, yr, ttl, pub, vol, pg, doi ->
                                        viewModel.saveCitation(type, aut, yr, ttl, pub, vol, pg, doi)
                                    }
                                )
                                "scholarships" -> ScholarshipFinderScreen(
                                    onBookmarkToggle = { sch ->
                                        viewModel.toggleBookmark(sch.id, "scholarship", sch.title, sch.country)
                                    }
                                )
                                "ai_writing" -> AiWritingAssistantScreen(
                                    uiState = aiWritingState,
                                    onDraftTextChange = { viewModel.updateDraftText(it) },
                                    onExecuteAction = { viewModel.executeWritingAiAction(it) },
                                    onApplySuggestion = { viewModel.applyAiSuggestionToDraft() },
                                    onDismissSuggestion = { viewModel.dismissAiSuggestion() },
                                    onSaveDraft = { viewModel.saveCurrentDraft() }
                                )
                                "templates" -> ResearchTemplatesScreen()
                                "career" -> CareerDevelopmentScreen()
                                "news" -> NewsScreen()
                                "search" -> SearchScreen(
                                    searchQuery = searchQuery,
                                    onQueryChange = { viewModel.updateSearchQuery(it) },
                                    onNavigateBack = { viewModel.navigateTo("home") },
                                    onNavigate = { viewModel.navigateTo(it) }
                                )
                                "bookmarks" -> BookmarksScreen(
                                    bookmarks = bookmarks,
                                    citations = citations,
                                    drafts = drafts
                                )
                                "settings" -> SettingsScreen(
                                    isDarkMode = isDarkMode,
                                    aiCredits = aiCredits,
                                    onToggleDarkMode = { viewModel.toggleDarkMode(it) },
                                    onWatchAd = {
                                        viewModel.rewardCreditUnlocked()
                                        Toast.makeText(context, "+5 AI Research Credits Unlocked!", Toast.LENGTH_SHORT).show()
                                    },
                                    onNavigateBack = { viewModel.navigateTo("home") }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
