package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import kotlinx.coroutines.launch

@Composable
fun Handson3Screen() {

    val holder = remember {
        UserListStateHolder()
    }

    val state by holder.state.collectAsState()

    LaunchedEffect(Unit) {
        holder.load()
    }

    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text(
            text = "Hands-on 3: User List"
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        when (val currentState = state) {

            // Kondisi Loading
            is UiState.Loading -> {

                CircularProgressIndicator()

                Text(
                    text = "Sedang memuat data..."
                )
            }

            is UiState.Success -> {

                Text(
                    text = "Daftar Pengguna"
                )

                LazyColumn {

                    items(currentState.users) { user ->

                        Column(
                            modifier = Modifier.padding(
                                vertical = 8.dp
                            )
                        ) {

                            Text(
                                text = "ID: ${user.id}"
                            )

                            Text(
                                text = "Nama: ${user.name}"
                            )

                            Text(
                                text = "Email: ${user.email}"
                            )
                        }
                    }
                }
            }

            is UiState.Error -> {

                Text(
                    text = "Terjadi Kesalahan"
                )

                Text(
                    text = currentState.message
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                Button(
                    onClick = {
                        scope.launch {
                            holder.load()
                        }
                    }
                ) {
                    Text("Coba Lagi")
                }
            }
        }
    }
}
