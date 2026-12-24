
package com.example.a211023_adriana_norizal_lab1

import androidx.room.Entity
import androidx.room.PrimaryKey



@Entity(tableName = "study_activities")
data class StudyActivityEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val subject: String,
    val description: String,
    val isCompleted: Boolean = false
)
