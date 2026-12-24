package com.example.a211023_adriana_norizal_lab1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.FirebaseApp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.Timestamp


data class CommunityPost(
    val message: String = "",
    val author: String = "StudyHub student",
    val createdAt: com.google.firebase.Timestamp? = null
)


@Composable
fun StudyCommunityScreen(onBack: () -> Unit) {
    val context = androidx.compose.ui.platform.LocalContext.current
    var message by remember { mutableStateOf("") }
    var posts by remember { mutableStateOf<List<CommunityPost>>(emptyList()) }
    var status by remember { mutableStateOf("Connect Firebase to load community posts.") }
    var ready by remember { mutableStateOf(false) }

    // Firebase needs the project's own google-services.json file.
    LaunchedEffect(Unit) {
        ready = FirebaseApp.getApps(context).isNotEmpty()
        if (ready) status = "Connected to Firebase. Loading community posts..."
        else status = "Firebase setup required: add your own google-services.json file."
    }

    DisposableEffect(ready) {
        var registration: ListenerRegistration? = null
        if (ready) {
            try {
                registration = FirebaseFirestore.getInstance()
                    .collection("study_tips")
                    .addSnapshotListener { snapshot, error ->
                        if (error != null) {
                            status = "Could not load posts: ${error.localizedMessage}"
                        } else {
                            posts = snapshot?.documents?.mapNotNull { doc ->
                                doc.toObject(CommunityPost::class.java)
                            } ?: emptyList()
                            status = "Community posts updated from Firestore."
                        }
                    }
            } catch (e: Exception) {
                status = "Firebase error: ${e.localizedMessage}"
            }
        }
        onDispose { registration?.remove() }
    }

    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Study Community", style = MaterialTheme.typography.headlineMedium)
        Text("Share a simple study tip with other StudyHub learners.")
        Spacer(Modifier.height(8.dp))
        Text(status, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
        OutlinedTextField(
            value = message,
            onValueChange = { message = it },
            label = { Text("Your study tip") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 2
        )
        Button(
            onClick = {
                if (!ready) {
                    status = "Please configure Firebase before sharing."
                } else if (message.isNotBlank()) {
                    val post = CommunityPost(
                        message = message.trim(),
                        author = "StudyHub student",
                        createdAt = Timestamp.now()
                    )

                    FirebaseFirestore.getInstance().collection("study_tips")
                        .add(post)
                        .addOnSuccessListener {
                            message = ""
                            status = "Your study tip was shared to Firestore."
                        }
                        .addOnFailureListener {
                            status = "Could not share: ${it.localizedMessage}"
                        }
                }
            },
            enabled = message.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) { Text("Share study tip") }
        Spacer(Modifier.height(8.dp))
        LazyColumn(Modifier.weight(1f)) {
            items(posts) { post ->
                Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(Modifier.padding(12.dp)) {
                        Text(post.message, style = MaterialTheme.typography.bodyLarge)
                        Text(post.author, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
        OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Back") }
    }
}
