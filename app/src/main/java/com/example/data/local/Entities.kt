package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val id: String,
    val itemType: String, // "article", "scholarship", "template", "ai_tool"
    val title: String,
    val subtitle: String,
    val extraData: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "drafts")
data class DraftEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val content: String,
    val wordCount: Int,
    val charCount: Int,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "citations")
data class CitationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val itemType: String, // Book, Journal Article, Website, Government Report, Newspaper, Conference Paper, Thesis
    val authors: String,
    val year: String,
    val title: String,
    val sourcePublisher: String,
    val inTextCitation: String,
    val referenceCitation: String,
    val timestamp: Long = System.currentTimeMillis()
)
