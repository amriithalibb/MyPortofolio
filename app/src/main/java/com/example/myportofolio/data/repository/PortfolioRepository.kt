package com.example.myportofolio.data.repository

import com.example.myportofolio.data.model.Education
import com.example.myportofolio.data.model.Experience
import com.example.myportofolio.data.model.PersonalInfo
import com.example.myportofolio.data.model.Project
import com.example.myportofolio.data.model.SkillCategory

object PortfolioRepository {

    val personalInfo = PersonalInfo(
        fullName = "Mohammad Ambri Thalib",
        displayName = "Amri",
        location = "South Jakarta, Indonesia",
        headline = "Information Systems Student | Android & Web Developer | UI/UX Enthusiast | PR & Community Lead",
        bio = "Fifth-semester Information Systems undergraduate student at Universitas Trilogi with hands-on experience in Kotlin Android development, UI/UX design in Figma, Python data analysis, and campus tech community leadership. Passionate about building user-centered digital solutions and driving impactful tech initiatives.",
        linkedInUrl = "https://www.linkedin.com/in/mohammad-ambri-thalib-279009323/",
        email = "amriithalibb@gmail.com"
    )

    val education = Education(
        institution = "Universitas Trilogi (Jakarta, Indonesia)",
        degree = "Bachelor of Information Systems (Sistem Informasi) — 5th Semester Undergraduate"
    )

    val experiences = listOf(
        Experience(
            id = 1,
            role = "Coordinator of Learning & Development (L&D) & Core Team",
            organization = "Google Developer Groups on Campus (GDGoC) Trilogi University",
            period = "2026",
            highlights = listOf(
                "Led technology trend scouting and formulated workshop curricula for developer community events.",
                "Organized tech events, including hands-on workshops such as 'Build With AI'.",
                "Conducted member recruitment interviews and mentored core team participants."
            )
        ),
        Experience(
            id = 2,
            role = "Coordinator / Head of Public Relations (Humas)",
            organization = "Himpunan Mahasiswa Sistem Informasi (HIMASI) Universitas Trilogi",
            period = "2026",
            highlights = listOf(
                "Managed external communications, institutional outreach, and media partnerships.",
                "Led recruitment interviews for incoming organization members.",
                "Oversee division monitoring, evaluation, and performance reporting."
            )
        ),
        Experience(
            id = 3,
            role = "Head of Public Relations",
            organization = "Teater Analogi",
            period = "2025 – 2026",
            highlights = listOf(
                "Directed public communication strategies, press engagements, and external relations.",
                "Managed event promotions, audience outreach, and brand visibility."
            )
        ),
        Experience(
            id = 4,
            role = "Research & Member Identification Team",
            organization = "SERI",
            period = "2025 – 2026",
            highlights = listOf(
                "Conducted detailed member profiling and organizational data mapping.",
                "Executed community research to analyze member feedback and engagement metrics."
            )
        ),
        Experience(
            id = 5,
            role = "Private Academic Tutor",
            organization = "Independent",
            period = "2026",
            highlights = listOf(
                "Delivered structured one-on-one elementary school tutoring sessions.",
                "Prepared lesson summaries and customized learning modules to track student progress."
            )
        )
    )

    val projectCategories = listOf("All", "Mobile & Web", "UI/UX", "Data")

    val projects = listOf(
        Project(
            id = 1,
            title = "Solvexa-QR",
            category = "Mobile & Web",
            role = "Hustler & Product Strategist",
            description = "QR-code-based campus facility reporting platform developed at Universitas Trilogi. Led customer discovery fieldwork across campus locations, prototyping, marketing strategy, and product pitching.",
            techStack = listOf("QR System", "Product Discovery", "Prototyping")
        ),
        Project(
            id = 2,
            title = "KasKu",
            category = "Mobile & Web",
            role = "Android Developer",
            description = "Personal finance management Android mobile app built with Kotlin in Android Studio featuring full CRUD operations, Room local database persistence, client-side validation, Explicit Intent navigation, and Dark/Light theme switching.",
            techStack = listOf("Kotlin", "Android Studio", "Room DB", "Material Design")
        ),
        Project(
            id = 3,
            title = "SIAKAD Universitas Trilogi UI/UX Redesign",
            category = "UI/UX",
            role = "UI/UX Designer",
            description = "Comprehensive before-and-after interface redesign case study of the Universitas Trilogi academic portal to improve usability, visual hierarchy, and student navigation flow.",
            techStack = listOf("Figma", "UI/UX Research", "Interactive Prototyping")
        ),
        Project(
            id = 4,
            title = "YouTube Comment Sentiment Analysis",
            category = "Data",
            role = "Data Analyst",
            description = "End-to-end data mining pipeline scraping, preprocessing, and classifying public sentiment from YouTube comment datasets into structured analytical reports.",
            techStack = listOf("Python", "VS Code", "Data Preprocessing", "Excel")
        )
    )

    val skillCategories = listOf(
        SkillCategory(
            name = "Mobile & Web",
            skills = listOf("Kotlin", "Android Studio", "Jetpack Compose", "XML Layouts", "Web Development")
        ),
        SkillCategory(
            name = "Design & Product",
            skills = listOf("Figma", "UI/UX Prototyping", "Customer Discovery", "Pitching")
        ),
        SkillCategory(
            name = "Data & Productivity",
            skills = listOf("Python", "Data Scraping", "Sentiment Analysis", "Microsoft Excel (Pivot Tables & Dashboards)")
        ),
        SkillCategory(
            name = "Leadership",
            skills = listOf("Public Relations", "Event Management", "Community Building")
        )
    )
}
