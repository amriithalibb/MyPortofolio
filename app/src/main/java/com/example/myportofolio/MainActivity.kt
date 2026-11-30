package com.example.myportofolio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.myportofolio.data.model.NavigationItem
import com.example.myportofolio.ui.components.PortfolioBottomBar
import com.example.myportofolio.ui.components.PortfolioTopAppBar
import com.example.myportofolio.ui.screens.ExperienceScreen
import com.example.myportofolio.ui.screens.ProfileScreen
import com.example.myportofolio.ui.screens.ProjectsScreen
import com.example.myportofolio.ui.screens.SkillsScreen
import com.example.myportofolio.ui.theme.MyPortofolioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PortfolioApp()
        }
    }
}

@Composable
fun PortfolioApp() {
    val systemInDark = isSystemInDarkTheme()
    var isDarkTheme by rememberSaveable { mutableStateOf(systemInDark) }
    var currentRoute by rememberSaveable { mutableStateOf(NavigationItem.PROFILE.route) }

    val topAppBarTitle = when (currentRoute) {
        NavigationItem.PROFILE.route -> "Profile & Overview"
        NavigationItem.EXPERIENCE.route -> "Experience & Leadership"
        NavigationItem.PROJECTS.route -> "Featured Projects"
        NavigationItem.SKILLS.route -> "Skills & Competencies"
        else -> "Mohammad Ambri Thalib"
    }

    MyPortofolioTheme(darkTheme = isDarkTheme) {
        Scaffold(
            topBar = {
                PortfolioTopAppBar(
                    title = topAppBarTitle,
                    isDarkTheme = isDarkTheme,
                    onToggleTheme = { isDarkTheme = !isDarkTheme }
                )
            },
            bottomBar = {
                PortfolioBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { item -> currentRoute = item.route }
                )
            },
            modifier = Modifier.fillMaxSize()
        ) { innerPadding ->
            when (currentRoute) {
                NavigationItem.PROFILE.route -> {
                    ProfileScreen(modifier = Modifier.padding(innerPadding))
                }
                NavigationItem.EXPERIENCE.route -> {
                    ExperienceScreen(modifier = Modifier.padding(innerPadding))
                }
                NavigationItem.PROJECTS.route -> {
                    ProjectsScreen(modifier = Modifier.padding(innerPadding))
                }
                NavigationItem.SKILLS.route -> {
                    SkillsScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
