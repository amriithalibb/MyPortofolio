package com.example.myportofolio.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.myportofolio.data.model.Project

@Entity(tableName = "projects")
data class ProjectEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val category: String,
    val role: String,
    val description: String,
    val techStack: String,
    val imagePath: String? = null
) {
    fun toProject(): Project {
        return Project(
            id = id,
            title = title,
            category = category,
            role = role,
            description = description,
            techStack = techStack.split(",").map { it.trim() }.filter { it.isNotEmpty() },
            imagePath = imagePath
        )
    }

    companion object {
        fun fromProject(project: Project): ProjectEntity {
            return ProjectEntity(
                id = project.id,
                title = project.title,
                category = project.category,
                role = project.role,
                description = project.description,
                techStack = project.techStack.joinToString(", "),
                imagePath = project.imagePath
            )
        }
    }
}
