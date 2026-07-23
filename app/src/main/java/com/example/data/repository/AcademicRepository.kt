package com.example.data.repository

import com.example.data.model.*

object AcademicRepository {

    fun getAcademicChapterGuides(): List<AcademicChapterGuide> {
        return listOf(
            AcademicChapterGuide(
                chapterNumber = 1,
                chapterTitle = "Chapter One: Introduction",
                overview = "Sets the foundation of your research project, outlining the background, problem statement, research questions, and scope.",
                sections = listOf(
                    ChapterSection(
                        sectionTitle = "Background of the Study",
                        explanation = "Provides historical, statistical, and conceptual context regarding the phenomenon under study.",
                        example = "In recent years, artificial intelligence integration in high schools has risen by 45% (Smith, 2023). However, pedagogical frameworks remain unstandardized...",
                        template = "1. Global context of [Topic]\n2. Regional/Local perspectives\n3. Observed gaps or trends\n4. Statement leading to research rationale",
                        commonMistakes = listOf("Starting too narrow without setting global context", "Failing to quote recent statistics", "Injecting personal bias without citations"),
                        tips = listOf("Use inverted pyramid structure (broad to narrow)", "Ensure citations are within the last 5 years")
                    ),
                    ChapterSection(
                        sectionTitle = "Statement of the Problem",
                        explanation = "Clearly identifies the gap in existing knowledge or practical dilemma that justifies this research.",
                        example = "Despite the growing usage of AI tools in literature synthesis, there is a lack of empirical evidence on how automated citations impact student critical reasoning skills...",
                        template = "While existing studies have explored [A], little attention has been paid to [B]. This gap leads to [consequence], making it essential to investigate...",
                        commonMistakes = listOf("Confusing a problem statement with a summary of literature", "Proposing solutions before investigating"),
                        tips = listOf("Keep it concise (1 to 1.5 pages)", "End with a powerful concluding synthesis")
                    ),
                    ChapterSection(
                        sectionTitle = "Research Questions & Objectives",
                        explanation = "Translates the problem statement into specific, measurable inquiry points.",
                        example = "1. What is the frequency of AI tool adoption among undergraduate researchers?\n2. How does AI-assisted drafting affect citation accuracy?",
                        template = "Primary Objective: To investigate the impact of [X] on [Y].\nSpecific Objectives:\n1. To examine...\n2. To determine...\n3. To evaluate...",
                        commonMistakes = listOf("Asking 'Yes/No' research questions", "Objectives that are unmeasurable"),
                        tips = listOf("Use Bloom's taxonomy action verbs (e.g., Examine, Assess, Evaluate)")
                    )
                )
            ),
            AcademicChapterGuide(
                chapterNumber = 2,
                chapterTitle = "Chapter Two: Literature Review",
                overview = "Critically reviews relevant empirical, theoretical, and conceptual literature related to the topic.",
                sections = listOf(
                    ChapterSection(
                        sectionTitle = "Conceptual Framework",
                        explanation = "Defines and connects the key concepts, variables, and theoretical terms of the study.",
                        example = "Independent Variable: AI Prompt Structure -> Dependent Variable: Academic Essay Coherence.",
                        template = "1. Definition of Key Variables\n2. Interaction Model\n3. Hypothesized Relationships",
                        commonMistakes = listOf("Treating conceptual framework as a simple dictionary of terms", "Missing relationship arrows in diagrams"),
                        tips = listOf("Illustrate with a clear conceptual diagram box model")
                    ),
                    ChapterSection(
                        sectionTitle = "Theoretical Framework",
                        explanation = "Identifies established theories that ground the research methodology and findings.",
                        example = "Constructivist Learning Theory (Piaget, 1970) provides the foundation for evaluating how students build knowledge through interactive AI tools.",
                        template = "1. Originator & Year of Theory\n2. Core Assumptions\n3. Relevance to Current Research",
                        commonMistakes = listOf("Listing theories without linking them directly to study variables"),
                        tips = listOf("Select 1 to 2 strong foundational theories rather than 5 shallow ones")
                    )
                )
            ),
            AcademicChapterGuide(
                chapterNumber = 3,
                chapterTitle = "Chapter Three: Research Methodology",
                overview = "Details the research design, population, sampling method, instruments, and data analysis procedures.",
                sections = listOf(
                    ChapterSection(
                        sectionTitle = "Research Design",
                        explanation = "Describes the blueprint of the investigation (e.g., Quantitative Survey, Qualitative Case Study, Mixed Methods).",
                        example = "This study adopts a descriptive cross-sectional survey design to capture current practices across 5 universities.",
                        template = "The study utilizes a [Design Name] design to collect data regarding [Variables] across [Target Group]...",
                        commonMistakes = listOf("Failing to justify why the selected design was chosen over others"),
                        tips = listOf("State the research paradigm (Positivist, Interpretivist, or Pragmatist)")
                    )
                )
            ),
            AcademicChapterGuide(
                chapterNumber = 4,
                chapterTitle = "Chapter Four: Data Presentation & Analysis",
                overview = "Presents empirical data using tables, charts, statistical test results, and thematic narrative analysis.",
                sections = listOf(
                    ChapterSection(
                        sectionTitle = "Presentation of Results",
                        explanation = "Displays raw findings linked directly to research questions without subjective bias.",
                        example = "Table 4.1 shows that 78.4% of respondents (n=312) utilize automated citation generators weekly...",
                        template = "To answer Research Question 1, descriptive statistics were calculated as summarized in Table 4.1...",
                        commonMistakes = listOf("Repeating every single figure from a table in the body text"),
                        tips = listOf("Highlight key trends, highest/lowest percentages, and statistically significant values")
                    )
                )
            ),
            AcademicChapterGuide(
                chapterNumber = 5,
                chapterTitle = "Chapter Five: Discussion, Conclusion & Recommendations",
                overview = "Interprets results against existing literature, draws final conclusions, and provides practical/policy recommendations.",
                sections = listOf(
                    ChapterSection(
                        sectionTitle = "Discussion of Findings",
                        explanation = "Compares empirical results with the literature cited in Chapter Two.",
                        example = "The finding that AI tools enhance drafting speed corroborates Johnson (2022) but contrasts with Adams (2021)...",
                        template = "The findings revealed that [Key Result]. This aligns with prior studies by [Author, Year] who noted...",
                        commonMistakes = listOf("Introducing new references not mentioned in Chapter Two"),
                        tips = listOf("Explain WHY your findings agree or disagree with previous authors")
                    )
                )
            )
        )
    }

    fun getSampleScholarships(): List<Scholarship> {
        return listOf(
            Scholarship(
                id = "sch_1",
                title = "Erasmus Mundus Joint Master Degree Scholarship",
                country = "European Union (Multiple Countries)",
                university = "Consortium of European Universities",
                level = "Masters",
                deadline = "15 Jan 2027",
                eligibility = "Open to international students worldwide. Requires a Bachelor's degree with high academic honors.",
                officialWebsite = "https://erasmus-plus.ec.europa.eu",
                applicationLink = "https://erasmus-plus.ec.europa.eu/opportunities/opportunities-for-individuals/students/erasmus-mundus-joint-masters",
                isFullyFunded = true
            ),
            Scholarship(
                id = "sch_2",
                title = "Fulbright Foreign Student Program",
                country = "United States",
                university = "Accredited US Universities",
                level = "Masters / PhD",
                deadline = "11 Oct 2026",
                eligibility = "Graduates and young professionals. Full tuition, living stipend, healthcare, and airfare covered.",
                officialWebsite = "https://foreign.fulbrightonline.org",
                applicationLink = "https://foreign.fulbrightonline.org/about/foreign-student-program",
                isFullyFunded = true
            ),
            Scholarship(
                id = "sch_3",
                title = "DAAD EPOS Scholarships for Development Studies",
                country = "Germany",
                university = "German Public Higher Education Institutions",
                level = "Masters / PhD",
                deadline = "30 Nov 2026",
                eligibility = "Applicants from developing nations with at least 2 years of professional work experience.",
                officialWebsite = "https://www.daad.de",
                applicationLink = "https://www.daad.de/en/study-and-research-in-germany/scholarships/",
                isFullyFunded = true
            ),
            Scholarship(
                id = "sch_4",
                title = "Gates Cambridge Scholarship",
                country = "United Kingdom",
                university = "University of Cambridge",
                level = "Postdoctoral / PhD",
                deadline = "03 Dec 2026",
                eligibility = "Outstanding academic achievement, leadership potential, and commitment to improving lives of others.",
                officialWebsite = "https://www.gatescambridge.org",
                applicationLink = "https://www.gatescambridge.org/apply/",
                isFullyFunded = true
            ),
            Scholarship(
                id = "sch_5",
                title = "Commonwealth International Doctoral Grant",
                country = "United Kingdom & Commonwealth",
                university = "UK Member Universities",
                level = "PhD",
                deadline = "20 Dec 2026",
                eligibility = "Citizens of Commonwealth nations demonstrating exceptional research proposal quality.",
                officialWebsite = "https://cscuk.fcdo.gov.uk",
                applicationLink = "https://cscuk.fcdo.gov.uk/scholarships/",
                isFullyFunded = true
            ),
            Scholarship(
                id = "sch_6",
                title = "MEXT Undergraduate Government Fellowship",
                country = "Japan",
                university = "Japanese National Universities",
                level = "Undergraduate",
                deadline = "15 May 2027",
                eligibility = "High school graduates aged 17-25 with strong performance in Mathematics and Science.",
                officialWebsite = "https://www.mext.go.jp",
                applicationLink = "https://www.studyinjapan.go.jp/en/planning/scholarship/",
                isFullyFunded = true
            )
        )
    }

    fun getResearchTemplates(): List<ResearchTemplateItem> {
        return listOf(
            ResearchTemplateItem(
                id = "tmpl_1",
                title = "Standard Research Proposal Template",
                category = "Research Proposal",
                description = "Complete 10-page structural template for postgraduate and grant funding proposals.",
                content = """
TITLE OF RESEARCH PROPOSAL
Candidate Name: [Your Name]
Department: [Your Department]
Institution: [Your Institution]

1. INTRODUCTION & BACKGROUND
- Provide concise context (2-3 paragraphs).
- Cite major contemporary works.

2. PROBLEM STATEMENT
- Define the specific knowledge gap.

3. RESEARCH QUESTIONS & OBJECTIVES
- Question 1: ...
- Objective 1: To analyze ...

4. PROPOSED METHODOLOGY
- Design: Quantitative / Qualitative / Mixed
- Target Population & Sampling Size
- Instrument & Analytical Software (e.g. SPSS, R, NVivo)

5. EXPECTED CONTRIBUTIONS & TIMELINE (GANTT CHART)
                """.trimIndent()
            ),
            ResearchTemplateItem(
                id = "tmpl_2",
                title = "Academic Survey Questionnaire Template",
                category = "Questionnaire",
                description = "Likert-scale 5-point measurement instrument with informed consent statement.",
                content = """
PART A: INFORMED CONSENT
Dear Respondent,
You are invited to participate in a academic study titled '[Study Title]'. Participation is strictly voluntary and anonymous.

PART B: DEMOGRAPHIC DATA
1. Gender: [ ] Male  [ ] Female  [ ] Prefer not to say
2. Educational Qualification: [ ] Bachelor  [ ] Master  [ ] PhD
3. Years of Research Experience: [ ] < 2 yrs  [ ] 2-5 yrs  [ ] > 5 yrs

PART C: LIKERT SCALE MEASUREMENT
(1 = Strongly Disagree, 2 = Disagree, 3 = Neutral, 4 = Agree, 5 = Strongly Agree)
Section 1: Adoption of Digital Writing Assistants
- Item 1.1: I frequently use automated citation tools for drafts. [1] [2] [3] [4] [5]
- Item 1.2: AI tools improve my sentence structure coherence.  [1] [2] [3] [4] [5]
                """.trimIndent()
            ),
            ResearchTemplateItem(
                id = "tmpl_3",
                title = "Ethical Participant Consent Form",
                category = "Consent Form",
                description = "Standard Institutional Review Board (IRB) approved participant consent form.",
                content = """
INFORMED CONSENT FORM FOR HUMAN PARTICIPANTS

Protocol Title: [Project Title]
Principal Investigator: [Investigator Name]
Contact Email: [Email Address]

I confirm that:
1. I have read and understood the information sheet for the above study.
2. I have had the opportunity to ask questions and received satisfactory answers.
3. I understand that my participation is voluntary and I am free to withdraw at any time.
4. I agree to the audio recording / data collection for research purposes.

Participant Signature: ______________________ Date: ___________
                """.trimIndent()
            ),
            ResearchTemplateItem(
                id = "tmpl_4",
                title = "2-Page Academic Concept Note",
                category = "Concept Note",
                description = "Sleek executive concept note for quick advisor approval and preliminary funding.",
                content = """
CONCEPT NOTE: [WORKING TITLE]

1. PROJECT SUMMARY (150 Words)
Brief overview of the research dilemma and main proposal.

2. RATIONALE & SIGNIFICANCE
Why this study is required immediately in current academic discourse.

3. METHODOLOGICAL BRIEF
Data collection strategy and expected outcomes.

4. ESTIMATED BUDGET & RESOURCE REQUIREMENT
Itemized breakdown of research expenses.
                """.trimIndent()
            )
        )
    }

    fun getNewsArticles(): List<NewsArticle> {
        return listOf(
            NewsArticle(
                id = "news_1",
                title = "Global Research Grants 2026 Announced for AI and Climate Science",
                category = "Research News",
                summary = "The International Science Foundation releases $50M in funding opportunities for interdisciplinary research.",
                date = "22 Jul 2026",
                source = "Global Academic Review",
                fullText = "The International Science Foundation today announced a major funding initiative aimed at accelerating interdisciplinary climate and artificial intelligence research across developing nations..."
            ),
            NewsArticle(
                id = "news_2",
                title = "APA 7th Edition Updates Guidelines for Generative AI Citations",
                category = "University Updates",
                summary = "Updated standards clarify how researchers should reference model outputs, prompts, and code repositories.",
                date = "18 Jul 2026",
                source = "American Psychological Association",
                fullText = "In response to widespread integration of AI in academic literature, new citation guidelines mandate including initial prompt parameters as supplementary appendices..."
            ),
            NewsArticle(
                id = "news_3",
                title = "Top 10 Fully Funded PhD Fellowships Open for Spring Admissions",
                category = "Scholarship News",
                summary = "Explore competitive doctoral grants offering monthly stipends, health insurance, and research conference allowances.",
                date = "15 Jul 2026",
                source = "ScholarMind Insights",
                fullText = "Universities across Germany, Japan, and the United States have opened applications for fully funded doctoral seats with comprehensive research allowances..."
            )
        )
    }

    fun generateApaCitation(
        itemType: String,
        authors: String,
        year: String,
        title: String,
        sourcePublisher: String,
        volumeIssue: String = "",
        pages: String = "",
        urlDoi: String = ""
    ): Pair<String, String> {
        val authorList = if (authors.isBlank()) "Author, A. A." else authors
        val yearFormatted = if (year.isBlank()) "(n.d.)" else "($year)"
        val cleanTitle = if (title.isBlank()) "Untitled Work" else title

        val inText = when {
            authorList.contains("&") || authorList.contains(",") -> {
                val firstAuthor = authorList.split(",").firstOrNull()?.trim() ?: authorList
                "($firstAuthor et al., $year)"
            }
            else -> "($authorList, $year)"
        }

        val reference = when (itemType.lowercase()) {
            "book" -> "$authorList $yearFormatted. $cleanTitle. $sourcePublisher."
            "journal article", "journal" -> {
                val volStr = if (volumeIssue.isNotBlank()) ", $volumeIssue" else ""
                val pageStr = if (pages.isNotBlank()) ", $pages" else ""
                val doiStr = if (urlDoi.isNotBlank()) " $urlDoi" else ""
                "$authorList $yearFormatted. $cleanTitle. $sourcePublisher$volStr$pageStr.$doiStr"
            }
            "website" -> {
                val urlStr = if (urlDoi.isNotBlank()) " $urlDoi" else ""
                "$authorList $yearFormatted. $cleanTitle. $sourcePublisher.$urlStr"
            }
            else -> "$authorList $yearFormatted. $cleanTitle. $sourcePublisher. ${if (urlDoi.isNotBlank()) urlDoi else ""}"
        }

        return Pair(inText, reference)
    }
}
