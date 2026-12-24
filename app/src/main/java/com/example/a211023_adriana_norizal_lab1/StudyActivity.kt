
package com.example.a211023_adriana_norizal_lab1

/*data structure for a student's study activity*/

data class StudyActivity(
    val id: Int,
    val title: String,
    val subject: String,
    val description: String,
    val isCompleted: Boolean = false
)
