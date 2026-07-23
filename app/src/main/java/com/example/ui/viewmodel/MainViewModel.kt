package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.BookmarkEntity
import com.example.data.local.CitationEntity
import com.example.data.local.DraftEntity
import com.example.data.model.*
import com.example.data.remote.GeminiRepository
import com.example.data.repository.AcademicRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class UserProfile(
    val name: String = "Dr. Alex Taylor",
    val email: String = "alex.taylor@scholar.edu",
    val isGuest: Boolean = false,
    val profileImage: String = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=150"
)

data class AiResearchUiState(
    val queryPrompt: String = "",
    val selectedCategory: String = "General Q&A",
    val isLoading: Boolean = false,
    val responseText: String = "",
    val errorMessage: String? = null,
    val chatHistory: List<Pair<String, String>> = emptyList()
)

data class AiWritingUiState(
    val documentTitle: String = "Impact of LLMs on Academic Integrity",
    val documentContent: String = "The integration of large language models into the educational landscape necessitates a fundamental re-evaluation of pedagogical approaches. While these tools offer unprecedented support for literature synthesis and drafting, they also pose significant challenges to traditional notions of authorship. Preliminary data suggests that student engagement with AI assistants correlates with a higher volume of output, though the qualitative impact on critical thinking remains a subject of intense debate among academic boards.",
    val wordCount: Int = 84,
    val charCount: Int = 520,
    val isAiProcessing: Boolean = false,
    val aiSuggestionText: String? = null,
    val undoStack: List<String> = emptyList(),
    val redoStack: List<String> = emptyList()
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val dao = db.appDao()
    private val geminiRepo = GeminiRepository()

    // Auth & App Preferences
    private val _userProfile = MutableStateFlow(UserProfile())
    val userProfile: StateFlow<UserProfile> = _userProfile.asStateFlow()

    private val _isDarkMode = MutableStateFlow(false)
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()

    private val _currentScreen = MutableStateFlow("splash")
    val currentScreen: StateFlow<String> = _currentScreen.asStateFlow()

    // Global Search
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // AI Research Assistant State
    private val _aiResearchState = MutableStateFlow(AiResearchUiState())
    val aiResearchState: StateFlow<AiResearchUiState> = _aiResearchState.asStateFlow()

    // AI Writing Assistant State
    private val _aiWritingState = MutableStateFlow(AiWritingUiState())
    val aiWritingState: StateFlow<AiWritingUiState> = _aiWritingState.asStateFlow()

    // Local Data
    val bookmarks: StateFlow<List<BookmarkEntity>> = dao.getAllBookmarks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val savedCitations: StateFlow<List<CitationEntity>> = dao.getAllCitations()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val savedDrafts: StateFlow<List<DraftEntity>> = dao.getAllDrafts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // AdMob Reward Credits
    private val _aiCredits = MutableStateFlow(10)
    val aiCredits: StateFlow<Int> = _aiCredits.asStateFlow()

    fun navigateTo(screen: String) {
        _currentScreen.value = screen
    }

    fun toggleDarkMode(enabled: Boolean) {
        _isDarkMode.value = enabled
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun loginAsGuest() {
        _userProfile.value = UserProfile(
            name = "Guest Scholar",
            email = "guest@scholarmind.ai",
            isGuest = true
        )
        navigateTo("home")
    }

    fun loginWithEmail(email: String) {
        _userProfile.value = UserProfile(
            name = email.substringBefore("@").replaceFirstChar { it.uppercase() },
            email = email,
            isGuest = false
        )
        navigateTo("home")
    }

    // AI Research Assistant Logic
    fun setAiResearchQuery(prompt: String) {
        _aiResearchState.update { it.copy(queryPrompt = prompt) }
    }

    fun setAiResearchCategory(category: String) {
        _aiResearchState.update { it.copy(selectedCategory = category) }
    }

    fun sendResearchPrompt(customPrompt: String? = null) {
        val promptToSend = customPrompt ?: _aiResearchState.value.queryPrompt
        if (promptToSend.isBlank()) return

        _aiResearchState.update { it.copy(isLoading = true, errorMessage = null) }

        val systemPrompt = "You are ScholarMind AI, an elite academic research assistant specializing in university-level research methodology, literature reviews, statistical analysis, and thesis structuring. Provide authoritative, concise, and structured responses with clear bullet points."

        viewModelScope.launch {
            val result = geminiRepo.generateAiResponse(promptToSend, systemPrompt)
            result.onSuccess { text ->
                val newHistory = _aiResearchState.value.chatHistory + Pair(promptToSend, text)
                _aiResearchState.update {
                    it.copy(
                        isLoading = false,
                        responseText = text,
                        queryPrompt = "",
                        chatHistory = newHistory
                    )
                }
            }.onFailure { err ->
                _aiResearchState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = err.localizedMessage ?: "Failed to generate AI response."
                    )
                }
            }
        }
    }

    // AI Writing Assistant Logic
    fun updateDraftText(newText: String) {
        val words = if (newText.isBlank()) 0 else newText.trim().split("\\s+".toRegex()).size
        val chars = newText.length
        
        _aiWritingState.update { current ->
            val newUndo = current.undoStack + current.documentContent
            current.copy(
                documentContent = newText,
                wordCount = words,
                charCount = chars,
                undoStack = newUndo
            )
        }
    }

    fun executeWritingAiAction(actionType: String) {
        val currentContent = _aiWritingState.value.documentContent
        if (currentContent.isBlank()) return

        _aiWritingState.update { it.copy(isAiProcessing = true) }

        val prompt = when (actionType.lowercase()) {
            "summarize" -> "Summarize the following academic draft into 2 concise paragraphs:\n\n$currentContent"
            "check citation" -> "Analyze the following academic text and highlight statements that require academic citations or references:\n\n$currentContent"
            "paraphrase" -> "Paraphrase the following academic text in an authoritative scholarly voice:\n\n$currentContent"
            "translate" -> "Translate and refine the following text into clear academic English:\n\n$currentContent"
            "expand" -> "Expand upon the key arguments in this text with deeper academic context:\n\n$currentContent"
            else -> "Improve grammar and academic style for:\n\n$currentContent"
        }

        viewModelScope.launch {
            val result = geminiRepo.generateAiResponse(prompt)
            result.onSuccess { response ->
                _aiWritingState.update {
                    it.copy(
                        isAiProcessing = false,
                        aiSuggestionText = response
                    )
                }
            }.onFailure { err ->
                _aiWritingState.update {
                    it.copy(
                        isAiProcessing = false,
                        aiSuggestionText = "Unable to process text: ${err.localizedMessage}"
                    )
                }
            }
        }
    }

    fun applyAiSuggestionToDraft() {
        val suggestion = _aiWritingState.value.aiSuggestionText ?: return
        updateDraftText(suggestion)
        _aiWritingState.update { it.copy(aiSuggestionText = null) }
    }

    fun dismissAiSuggestion() {
        _aiWritingState.update { it.copy(aiSuggestionText = null) }
    }

    // Bookmarks & Database Operations
    fun toggleBookmark(id: String, type: String, title: String, subtitle: String) {
        viewModelScope.launch {
            val exists = dao.isBookmarked(id)
            if (exists) {
                dao.deleteBookmarkById(id)
            } else {
                dao.insertBookmark(
                    BookmarkEntity(
                        id = id,
                        itemType = type,
                        title = title,
                        subtitle = subtitle
                    )
                )
            }
        }
    }

    fun saveCitation(
        itemType: String,
        authors: String,
        year: String,
        title: String,
        sourcePublisher: String,
        volumeIssue: String,
        pages: String,
        urlDoi: String
    ) {
        val (inText, ref) = AcademicRepository.generateApaCitation(
            itemType, authors, year, title, sourcePublisher, volumeIssue, pages, urlDoi
        )
        viewModelScope.launch {
            dao.insertCitation(
                CitationEntity(
                    itemType = itemType,
                    authors = authors,
                    year = year,
                    title = title,
                    sourcePublisher = sourcePublisher,
                    inTextCitation = inText,
                    referenceCitation = ref
                )
            )
        }
    }

    fun saveCurrentDraft() {
        val state = _aiWritingState.value
        viewModelScope.launch {
            dao.saveDraft(
                DraftEntity(
                    title = state.documentTitle,
                    content = state.documentContent,
                    wordCount = state.wordCount,
                    charCount = state.charCount
                )
            )
        }
    }

    fun rewardCreditUnlocked() {
        _aiCredits.update { it + 5 }
    }
}
