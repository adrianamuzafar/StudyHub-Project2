package com.example.a211023_adriana_norizal_lab1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a211023_adriana_norizal_lab1.ui.theme.AppTheme

@Composable
fun StudyHubNavigation(
    studentViewModel: StudentViewModel = viewModel()
) {
    StudyHubNavigation(
        student = studentViewModel.student,
        studyActivities = studentViewModel.studyActivities,
        onUpdateActivityCompletion = { id, isCompleted ->
            studentViewModel.updateActivityCompletion(id, isCompleted)
        },
        onAddStudyActivity = { title, subject, description ->
            studentViewModel.addStudyActivity(title, subject, description)
        },
        onUpdateStudent = { name, form ->
            studentViewModel.updateStudent(name, form)
        }
    )
}

@Composable
fun StudyHubNavigation(
    student: Student,
    studyActivities: List<StudyActivity>,
    onUpdateActivityCompletion: (Int, Boolean) -> Unit,
    onAddStudyActivity: (String, String, String) -> Unit,
    onUpdateStudent: (String, String) -> Unit
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            StudyHubHome(
                studentName = student.name,
                onProfileClick = {
                    navController.navigate("profile")
                },
                onAddActivityClick = {
                    navController.navigate("addactivity")
                },
                onMyStudyPlanClick = {
                    navController.navigate("myplan")
                },
                onProgressClick = {
                    navController.navigate("progress")
                },
                onResourcesClick = { navController.navigate("resources") },
                onCommunityClick = { navController.navigate("community") },
                onScannerClick = { navController.navigate("scanner") }
            )
        }

        composable("myplan") {
            MyStudyPlanScreen(
                studyActivities = studyActivities,
                onCompletionChange = { id, isCompleted ->
                    onUpdateActivityCompletion(id, isCompleted)
                },
                onProgressClick = {
                    navController.navigate("progress")
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }



        composable("progress") {
            LearningProgressScreen(
                studyActivities = studyActivities,
                onMotivationClick = {
                    navController.navigate("motivation")
                }
            )
        }


        composable("motivation") {
            StudyMotivationScreen(
                completedActivities = studyActivities.count {
                    it.isCompleted
                },
                onHomeClick = {
                    navController.navigate("home") {
                        popUpTo("home") {
                            inclusive = false
                        }
                        launchSingleTop = true
                    }
                }
            )
        }




        /*navigate to the profile route*/
        composable("profile") {
            StudentProfileScreen(
                student = student,
                onUpdateStudent = onUpdateStudent,
                onSaveClick = {
                    navController.navigate("myprofile")
                },
                onBackClick = {
                    navController.popBackStack()
                    /*popBackStack() is to go back to previous screen*/
                }
            )
        }

        composable("myprofile") {
            MyLearningProfileScreen(
                student = student,
                onBackClick = {
                    navController.popBackStack()
                },
                onHomeClick = {
                    navController.navigate("home") {
                        popUpTo("home") {
                            inclusive = false
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable("resources") {
            LearningResourcesScreen(onBack = { navController.popBackStack() })
        }

        composable("community") {
            StudyCommunityScreen(onBack = { navController.popBackStack() })
        }

        composable("scanner") {
            QrStudyScannerScreen(onBack = { navController.popBackStack() })
        }

        composable("addactivity") {
            AddStudyActivityScreen(
                onAddClick = { title, subject, description ->
                    onAddStudyActivity(title, subject, description)
                    navController.popBackStack()
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Composable
private fun StudentProfileScreen(
    student: Student,
    onUpdateStudent: (String, String) -> Unit,
    onSaveClick: () -> Unit,
    onBackClick: () -> Unit
) {
    var name by remember {
        mutableStateOf(student.name)
    }

    var form by remember {
        mutableStateOf(student.form)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Student Profile",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Student Name") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = form,
            onValueChange = { form = it },
            label = { Text("School Form (e.g. Form 2)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                onUpdateStudent(
                    name.trim(),
                    form.trim()
                )
                onSaveClick()
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = name.isNotBlank() && form.isNotBlank()
        ) {
            Text("Save Profile")
        }

        TextButton(
            onClick = onBackClick,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Back")
        }
    }
}

@Composable
private fun MyLearningProfileScreen(
    student: Student,
    onBackClick: () -> Unit,
    onHomeClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "My Learning Profile",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        ElevatedCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "Welcome, ${student.name}!",
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("School Form: ${student.form}")

                Spacer(modifier = Modifier.height(8.dp))

                Text("Keep learning and growing with StudyHub! 🌱")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onBackClick
        ) {
            Text("Back to Profile")
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = onHomeClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to StudyHub Home")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun StudyHubNavigationPreview() {
    AppTheme {
        StudyHubNavigation(
            student = Student(name = "Ali", form = "Form 3"),
            studyActivities = listOf(
                StudyActivity(id = 1, title = "Math Algebra", subject = "Mathematics", description = "Chapter 4 equations", isCompleted = true),
                StudyActivity(id = 2, title = "Physics Forces", subject = "Science", description = "Newton's laws", isCompleted = false)
            ),
            onUpdateActivityCompletion = { _, _ -> },
            onAddStudyActivity = { _, _, _ -> },
            onUpdateStudent = { _, _ -> }
        )
    }
}
