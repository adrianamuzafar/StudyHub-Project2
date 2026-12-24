
package com.example.a211023_adriana_norizal_lab1

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class StudentViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = StudyActivityRepository(
        StudyDatabase.getDatabase(application).studyActivityDao()
    )

    var student by mutableStateOf(Student())
        private set

    // Expose study activities as StateFlow
    val studyActivitiesFlow: StateFlow<List<StudyActivity>> =
        repository.allActivities
            .map { activities ->
                activities.map { activity ->
                    StudyActivity(
                        id = activity.id,
                        title = activity.title,
                        subject = activity.subject,
                        description = activity.description,
                        isCompleted = activity.isCompleted
                    )
                }
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )

    // Keep existing UI state updated
    var studyActivities by mutableStateOf(listOf<StudyActivity>())
        private set

    init {
        viewModelScope.launch {
            studyActivitiesFlow.collect { activities ->
                studyActivities = activities
            }
        }
    }

    fun updateStudent(name: String, form: String) {
        student = Student(
            name = name,
            form = form
        )
    }

    fun addStudyActivity(
        title: String,
        subject: String,
        description: String
    ) {
        viewModelScope.launch {
            repository.insertActivity(
                StudyActivityEntity(
                    title = title,
                    subject = subject,
                    description = description
                )
            )
        }
    }

    fun updateActivityCompletion(id: Int, isCompleted: Boolean) {
        viewModelScope.launch {
            repository.updateCompletion(id, isCompleted)
        }
    }
}
