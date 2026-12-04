package com.itera.pam.p7.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase

@Composable
fun Handson3Screen(database: AppDatabase) {

    val repository = remember {
        CatatanRepository(database)
    }

    val catatanList by repository.getAll()
        .collectAsState(initial = emptyList())

    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(16.dp)
    ) {

        Text("Hands-on 3: Offline-First Notes")

        Spacer(modifier = Modifier.padding(8.dp))

        OutlinedTextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul Catatan") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = isi,
            onValueChange = { isi = it },
            label = { Text("Isi Catatan") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                if (judul.isNotBlank() && isi.isNotBlank()) {
                    repository.tambah(judul, isi)

                    // Mengosongkan form
                    judul = ""
                    isi = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tambah Catatan")
        }

        Spacer(modifier = Modifier.padding(8.dp))

        Text("Daftar Catatan")

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(
                items = catatanList,
                key = { it.id }
            ) { catatan ->

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {
                        Text("Judul: ${catatan.judul}")
                        Text("Isi: ${catatan.isi}")

                        Row {
                            Button(
                                onClick = {
                                    repository.hapus(catatan.id)
                                }
                            ) {
                                Text("Hapus")
                            }
                        }
                    }
                }
            }
        }
    }
}
