


package com.example.a211023_adriana_norizal_lab1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun StudyMotivationScreen(
    completedActivities: Int,
    onHomeClick: () -> Unit
) {
    val message = when {
        completedActivities == 0 ->
            "Every great journey starts with one small step. Add your first study activity and begin! 🌱"

        completedActivities < 3 ->
            "Great start! You're making progress. Keep completing your study activities! 💪"

        completedActivities < 5 ->
            "Amazing work! You've completed several activities. Keep up the good effort! ⭐"

        else ->
            "You're a StudyHub superstar! Keep learning, growing and achieving your goals! 🏆"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "🌱",
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Stay Motivated!",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Remember, every small step counts. Keep going! 💚",
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onHomeClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("🏠 Back to Home")
        }
    }
}
