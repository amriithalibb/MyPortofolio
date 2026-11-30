package com.example.myportofolio.data.model

data class PersonalInfo(
    val fullName: String,
    val displayName: String,
    val location: String,
    val headline: String,
    val bio: String,
    val linkedInUrl: String,
    val email: String
)

data class Education(
    val institution: String,
    val degree: String
)

data class Experience(
    val id: Int,
    val role: String,
    val organization: String,
    val period: String,
    val highlights: List<String>
)

data class Project(
    val id: Int = 0,
    val title: String,
    val category: String,
    val role: String,
    val description: String,
    val techStack: List<String>,
    val imagePath: String? = null
)

data class SkillCategory(
    val name: String,
    val skills: List<String>
)

enum class NavigationItem(val route: String, val title: String) {
    PROFILE("profile", "Profile"),
    EXPERIENCE("experience", "Experience"),
    PROJECTS("projects", "Projects"),
    SKILLS("skills", "Skills")
}
