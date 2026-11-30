package com.example.myportofolio.ui.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myportofolio.data.local.PortfolioDatabase
import com.example.myportofolio.data.local.ProjectEntity
import com.example.myportofolio.data.model.Project
import com.example.myportofolio.data.repository.PortfolioRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

class PortfolioViewModel(application: Application) : AndroidViewModel(application) {
    private val database = PortfolioDatabase.getDatabase(application)
    private val dao = database.projectDao()

    val projectsState: StateFlow<List<Project>> = dao.getAllProjects()
        .map { entities ->
            if (entities.isEmpty()) {
                PortfolioRepository.projects
            } else {
                entities.map { it.toProject() }
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = PortfolioRepository.projects
        )

    init {
        // Pre-populate database with default projects on Dispatchers.IO if DB is empty
        viewModelScope.launch(Dispatchers.IO) {
            if (dao.getCount() == 0) {
                val initialProjects = PortfolioRepository.projects.map { ProjectEntity.fromProject(it) }
                dao.insertAll(initialProjects)
            }
        }
    }

    fun addProject(
        title: String,
        category: String,
        role: String,
        description: String,
        techStack: String,
        imageUri: Uri?
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            var savedImagePath: String? = null
            if (imageUri != null) {
                savedImagePath = copyImageToInternalStorage(imageUri)
            }

            val entity = ProjectEntity(
                title = title.trim(),
                category = category.trim(),
                role = role.trim(),
                description = description.trim(),
                techStack = techStack.trim(),
                imagePath = savedImagePath
            )
            dao.insertProject(entity)
        }
    }

    private suspend fun copyImageToInternalStorage(uri: Uri): String? = withContext(Dispatchers.IO) {
        val context = getApplication<Application>().applicationContext
        try {
            val fileName = "project_${System.currentTimeMillis()}.jpg"
            val file = File(context.filesDir, fileName)
            context.contentResolver.openInputStream(uri)?.use { inputStream ->
                FileOutputStream(file).use { outputStream ->
                    inputStream.copyTo(outputStream)
                }
            }
            file.absolutePath
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
