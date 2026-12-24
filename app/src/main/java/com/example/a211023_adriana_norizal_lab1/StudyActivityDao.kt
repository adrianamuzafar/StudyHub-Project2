
package com.example.a211023_adriana_norizal_lab1

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyActivityDao {

    @Insert
    suspend fun insertActivity(activity: StudyActivityEntity)

    @Query("SELECT * FROM study_activities ORDER BY id DESC")
    fun getAllActivities(): Flow<List<StudyActivityEntity>>

    @Query("UPDATE study_activities SET isCompleted = :isCompleted WHERE id = :id")
    suspend fun updateCompletion(id: Int, isCompleted: Boolean)
}
