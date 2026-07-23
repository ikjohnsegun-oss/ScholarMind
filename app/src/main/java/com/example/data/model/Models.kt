package com.example.data.model

data class Scholarship(
    val id: String,
    val title: String,
    val country: String,
    val university: String,
    val level: String, // Undergraduate, Masters, PhD, Postdoctoral, International, Fully Funded
    val deadline: String,
    val eligibility: String,
    val officialWebsite: String,
    val applicationLink: String,
    val isFullyFunded: Boolean = true,
    val isBookmarked: Boolean = false
)

data class NewsArticle(
    val id: String,
    val title: String,
    val category: String, // Scholarship News, Research News, University Updates, Educational Opportunities
    val summary: String,
    val date: String,
    val source: String,
    val fullText: String,
    val imageUrl: String = ""
)

data class AcademicChapterGuide(
    val chapterNumber: Int,
    val chapterTitle: String,
    val overview: String,
    val sections: List<ChapterSection>
)

data class ChapterSection(
    val sectionTitle: String,
    val explanation: String,
    val example: String,
    val template: String,
    val commonMistakes: List<String>,
    val tips: List<String>
)

data class ResearchTemplateItem(
    val id: String,
    val title: String,
    val category: String, // Research Proposal, Questionnaire, Consent Form, Concept Note, Seminar Paper, Project Format
    val description: String,
    val content: String,
    val fileExtension: String = "docx"
)
