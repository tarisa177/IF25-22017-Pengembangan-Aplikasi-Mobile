
package com.itera.pam.p10.latihan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.MockAiRepository
import kotlinx.coroutines.launch

// Hands-on 3: AI-Powered Chat UI

data class ChatMessage(val isUser: Boolean, val text: String)

@Composable
fun Handson3Screen() {

    // TODO 1: State messages
    var messages by remember {
        mutableStateOf(listOf<ChatMessage>())
    }

    // TODO 2: State input dan loading
    var input by remember {
        mutableStateOf("")
    }

    var isLoading by remember {
        mutableStateOf(false)
    }

    val scope = rememberCoroutineScope()
    val repository = remember {
        MockAiRepository()
    }

    // TODO 3: Tampilan chat
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Hands-on 3: AI-Powered Chat UI",
            style = MaterialTheme.typography.titleLarge
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(messages) { message ->

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (message.isUser) {
                        Arrangement.End
                    } else {
                        Arrangement.Start
                    }
                ) {
                    Text(
                        text = message.text,
                        modifier = Modifier
                            .background(
                                color = if (message.isUser) {
                                    MaterialTheme.colorScheme.primaryContainer
                                } else {
                                    MaterialTheme.colorScheme.secondaryContainer
                                },
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(12.dp)
                    )
                }
            }
        }

        if (isLoading) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CircularProgressIndicator()
                Text(
                    text = " AI sedang menjawab...",
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }

        // TODO 4: Input dan tombol kirim
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Ketik pesan...") },
                modifier = Modifier.weight(1f),
                enabled = !isLoading
            )

            Button(
                onClick = {
                    val question = input.trim()

                    if (question.isNotEmpty() && !isLoading) {

                        messages = messages + ChatMessage(
                            isUser = true,
                            text = question
                        )

                        input = ""
                        isLoading = true

                        scope.launch {
                            try {
                                val answer = repository.ask(question).getOrElse {
                                    "Error: ${it.message}"
                                }

                                messages = messages + ChatMessage(
                                    isUser = false,
                                    text = answer
                                )
                            } catch (e: Exception) {
                                messages = messages + ChatMessage(
                                    isUser = false,
                                    text = "Error: ${e.message}"
                                )
                            } finally {
                                isLoading = false
                            }
                        }
                    }
                },
                enabled = input.isNotBlank() && !isLoading,
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Text("Kirim")
            }
        }
    }
}
