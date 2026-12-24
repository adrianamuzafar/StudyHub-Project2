package com.example.a211023_adriana_norizal_lab1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

data class OpenLibraryResponse(val docs: List<BookResult> = emptyList())
data class BookResult(
    val title: String = "Untitled",
    val author_name: List<String>? = null,
    val first_publish_year: Int? = null
)

interface OpenLibraryApi {
    @GET("search.json")
    suspend fun searchBooks(@Query("q") query: String, @Query("limit") limit: Int = 10): OpenLibraryResponse
}

object OpenLibraryClient {
    val api: OpenLibraryApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://openlibrary.org/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(OpenLibraryApi::class.java)
    }
}

@Composable
fun LearningResourcesScreen(onBack: () -> Unit) {
    val scope = rememberCoroutineScope()
    var query by remember { mutableStateOf("science") }
    var books by remember { mutableStateOf<List<BookResult>>(emptyList()) }
    var loading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Learning Resources", style = MaterialTheme.typography.headlineMedium)
        Text("Search books using the free Open Library API.")
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(query, { query = it }, label = { Text("Book or subject") }, modifier = Modifier.fillMaxWidth())
        Button(
            onClick = {
                if (query.isNotBlank()) {
                    loading = true
                    error = ""
                    // API request runs on IO dispatcher.
                    scope.launch {
                        try {
                            books = withContext(Dispatchers.IO) {
                                OpenLibraryClient.api.searchBooks(query.trim()).docs
                            }
                        } catch (e: Exception) {
                            error = "Could not load books. Check your internet connection and try again."
                        } finally {
                            loading = false
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Search books") }
        if (loading) LinearProgressIndicator(Modifier.fillMaxWidth())
        if (error.isNotBlank()) Text(error, color = MaterialTheme.colorScheme.error)
        LazyColumn(Modifier.weight(1f)) {
            items(books) { book ->
                Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(Modifier.padding(12.dp)) {
                        Text(book.title, style = MaterialTheme.typography.titleMedium)
                        Text("Author: ${book.author_name?.take(2)?.joinToString() ?: "Not available"}")
                        Text("First published: ${book.first_publish_year ?: "Unknown"}")
                    }
                }
            }
        }
        OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Back") }
    }
}
