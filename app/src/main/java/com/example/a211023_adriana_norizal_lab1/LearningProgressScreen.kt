
package com.example.a211023_adriana_norizal_lab1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment

@Composable
fun LearningProgressScreen(
    studyActivities: List<StudyActivity>,
    onMotivationClick: () -> Unit
) {
    val totalActivities = studyActivities.size

    val completedActivities = studyActivities.count {
        it.isCompleted
    }

    val pendingActivities = totalActivities - completedActivities

    val progress = if (totalActivities > 0) {
        completedActivities.toFloat() / totalActivities
    } else {
        0f
    }

    val progressPercentage = (progress * 100).toInt()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = "Learning Progress 📊",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Text("Keep track of your learning journey!")

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ProgressCard(
                title = "Total Activities",
                value = totalActivities.toString(),
                modifier = Modifier.weight(1f)
            )

            ProgressCard(
                title = "Completed",
                value = completedActivities.toString(),
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ProgressCard(
                title = "Pending",
                value = pendingActivities.toString(),
                modifier = Modifier.weight(1f)
            )

            ProgressCard(
                title = "Progress",
                value = "$progressPercentage%",
                modifier = Modifier.weight(1f)
            )
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Overall Progress",
                    style = MaterialTheme.typography.titleLarge
                )

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                )

                Text(
                    text = "$progressPercentage% of your study activities completed!"
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onMotivationClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("🌱 Get Motivated")
        }
    }
}

@Composable
fun ProgressCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
