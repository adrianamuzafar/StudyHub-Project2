
package com.example.a211023_adriana_norizal_lab1

import kotlinx.coroutines.flow.Flow

class StudyActivityRepository(
    private val studyActivityDao: StudyActivityDao
) {

    val allActivities: Flow<List<StudyActivityEntity>> =
        studyActivityDao.getAllActivities()

    suspend fun insertActivity(activity: StudyActivityEntity) {
        studyActivityDao.insertActivity(activity)
    }

    suspend fun updateCompletion(id: Int, isCompleted: Boolean) {
        studyActivityDao.updateCompletion(id, isCompleted)
    }
}
