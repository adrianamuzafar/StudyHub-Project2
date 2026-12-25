
package com.example.a211023_adriana_norizal_lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.a211023_adriana_norizal_lab1.ui.theme.AppTheme

private val Green = Color(0xFF36764A)
private val LightGreen = Color(0xFFE5F0E5)
private val DarkText = Color(0xFF253329)
private val GreyText = Color(0xFF737B74)
private val Background = Color(0xFFF8FAF7)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AppTheme {
                StudyHubNavigation()
            }
        }
    }
}

@Composable
fun StudyHubHome(
    onProfileClick: () -> Unit = {},
    onAddActivityClick: () -> Unit = {},
    onMyStudyPlanClick: () -> Unit = {},
    onProgressClick: () -> Unit = {},
    onResourcesClick: () -> Unit = {},
    onCommunityClick: () -> Unit = {},
    onScannerClick: () -> Unit = {},
    studentName: String = ""
) {
    var searchText by remember { mutableStateOf("") }
    var searchResult by remember { mutableStateOf("") }
    var isProgressExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 20.dp, vertical = 16.dp)
            .padding(top = 24.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "StudyHub",
                        fontSize = 34.sp,
                        fontWeight = FontWeight.Bold,
                        color = Green
                    )

                    Text(
                        text = "LEARN • GROW • ACHIEVE",
                        fontSize = 12.sp,
                        color = LightGreen
                    )
                }

                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(LightGreen, RoundedCornerShape(50.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("⚙", fontSize = 23.sp, color = Green)
                }
            }

            // Welcome message
            Column {
                Text(
                    text = if (studentName.isNotBlank()) {
                        "Welcome, $studentName! 👋"
                    } else {
                        "Welcome to StudyHub! 👋"
                    },
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )

                Text(
                    text = "Your learning journey starts here.",
                    fontSize = 15.sp,
                    fontStyle = FontStyle.Normal,
                    color = GreyText
                )

                // Search subjects
                OutlinedTextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    label = { Text("Search subjects") },
                    placeholder = { Text("e.g. Mathematics") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Button(
                    onClick = {
                        searchResult = when (searchText.trim().lowercase()) {
                            "mathematics", "math" -> "Mathematics found! 🔢"
                            "science" -> "Science found! 🧪"
                            "english" -> "English found! 📚"
                            "history" -> "History found! 🏛️"
                            "computer science" -> "Computer Science found!"
                            "" -> "Please enter a subject name."
                            else -> "Subject not found. Try again!"
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Search")
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Student profile
                Button(
                    onClick = onProfileClick,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("My Student Profile")
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Add study activity
                Button(
                    onClick = onAddActivityClick,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("➕ Add Study Activity")
                }

                Spacer(modifier = Modifier.height(8.dp))

                // My study plan
                Button(
                    onClick = onMyStudyPlanClick,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("📋 My Study Plan")
                }

                // Learning resources
                Button(
                    onClick = onResourcesClick,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("📚 Learning Resources")
                }

                // Study community
                Button(
                    onClick = onCommunityClick,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("👥 Study Community")
                }

                // Study camera
                Button(
                    onClick = onScannerClick,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("📷 Study Camera")
                }

                if (searchResult.isNotEmpty()) {
                    Text(
                        text = searchResult,
                        color = Green,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            // Study streak
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.LightGray, RoundedCornerShape(16.dp))
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("🔥", fontSize = 28.sp)

                Column(
                    modifier = Modifier.padding(start = 12.dp)
                ) {
                    Text(
                        text = "Your study streak",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Green
                    )

                    Text(
                        text = "0 days — start learning today!",
                        fontSize = 13.sp,
                        color = DarkText
                    )
                }
            }

            // Learning progress
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .animateContentSize()
                    .clickable {
                        onProgressClick()
                    },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 4.dp
                )
            ) {
                Column(
                    modifier = Modifier.padding(14.dp)
                ) {
                    Text(
                        text = "My Learning Progress",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Overall progress",
                            fontSize = 13.sp,
                            color = GreyText
                        )

                        Text(
                            "0%",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Green
                        )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                            .height(10.dp)
                            .background(
                                LightGreen,
                                RoundedCornerShape(50.dp)
                            )
                    )

                    Text(
                        text = "Complete lessons and quizzes to track your progress.",
                        fontSize = 12.sp,
                        color = GreyText,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Daily motivation
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .animateContentSize()
                    .clickable {
                        isProgressExpanded = !isProgressExpanded
                    },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 4.dp
                )
            ) {
                Column(
                    modifier = Modifier.padding(14.dp)
                ) {
                    Text(
                        text = "✨ Daily Motivation",
                        color = Green,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = if (isProgressExpanded)
                            "Tap to hide your motivational quote ↑"
                        else
                            "Tap here for a motivational quote ↓",
                        color = Green,
                        fontSize = 13.sp
                    )

                    if (isProgressExpanded) {
                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "\"Believe you can and you're halfway there.\"",
                            color = DarkText,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Keep going! Every small step brings you closer to your goals. 🌱",
                            color = GreyText,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            // Subject heading
            Text(
                text = "Explore your subjects",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText,
                modifier = Modifier.padding(top = 5.dp)
            )

            // First row of subjects
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SubjectCard(
                    "🔢",
                    "Mathematics",
                    "Practice & solve",
                    Modifier.weight(1f)
                )

                SubjectCard(
                    "🧪",
                    "Science",
                    "Discover & learn",
                    Modifier.weight(1f)
                )
            }

            // Second row of subjects
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SubjectCard(
                    "📚",
                    "English",
                    "Read & write",
                    Modifier.weight(1f)
                )

                SubjectCard(
                    "🏛️",
                    "History",
                    "Explore the past",
                    Modifier.weight(1f)
                )
            }
        }

        // Bottom navigation
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(14.dp))
                .padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavigationItem("⌂", "Home", true)
            NavigationItem("⌕", "Explore", false)
            NavigationItem("♧", "Bookmarks", false)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun StudyHubHomePreview() {
    AppTheme {
        StudyHubHome()
    }
}

@Composable
fun SubjectCard(
    icon: String,
    title: String,
    description: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(Color.White, RoundedCornerShape(14.dp))
            .padding(14.dp)
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .background(LightGreen, RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(icon, fontSize = 20.sp)
        }

        Text(
            text = title,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = DarkText,
            modifier = Modifier.padding(top = 7.dp)
        )

        Text(
            text = description,
            fontSize = 12.sp,
            color = GreyText,
            modifier = Modifier.padding(top = 6.dp)
        )
    }
}

@Composable
fun NavigationItem(
    icon: String,
    label: String,
    selected: Boolean
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = icon,
            fontSize = 25.sp,
            color = if (selected) Green else GreyText
        )

        Text(
            text = label,
            fontSize = 11.sp,
            color = if (selected) Green else GreyText,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}
