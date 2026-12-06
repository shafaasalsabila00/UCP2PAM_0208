package com.example.ternakku.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.data.local.SessionManager
import com.example.ternakku.ui.viewmodel.HewanViewModel
import com.example.ternakku.ui.viewmodel.HewanViewModelFactory
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onAdd: () -> Unit,
    onItemClick: (Int) -> Unit,
    onLogout: () -> Unit,
    vm: HewanViewModel = viewModel(
        factory = HewanViewModelFactory(SessionManager(LocalContext.current))
    )
) {
    LaunchedEffect(Unit) { vm.loadList() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TernakKU") },
                actions = {
                    IconButton(onClick = onLogout) {
                        Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = "Logout")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAdd) { Icon(Icons.Default.Add, "Tambah") }
        }
    ) { pad ->
        Column(Modifier.padding(pad).fillMaxSize()) {
            OutlinedTextField(
                value = vm.query,
                onValueChange = { vm.query = it },
                label = { Text("Cari nama / jenis hewan") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
            )
            Box(Modifier.weight(1f).fillMaxWidth()) {
                val data = vm.filteredList
                when {
                    vm.loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                    vm.error != null -> Text(vm.error!!, Modifier.align(Alignment.Center))
                    vm.list.isEmpty() -> Text("Belum ada data", Modifier.align(Alignment.Center))
                    data.isEmpty() -> Text("Data tidak ditemukan", Modifier.align(Alignment.Center))
                    else -> LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(data, key = { it.id }) { h ->
                            Card(Modifier.fillMaxWidth().clickable { onItemClick(h.id) }) {
                                Column(Modifier.padding(16.dp)) {
                                    Text(
                                        h.nama.replaceFirstChar { it.uppercase() },
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text("${h.jenis.replaceFirstChar { it.uppercase() }} • ${formatRupiah(h.harga)}")
                                    Text(
                                        h.status.replaceFirstChar { it.uppercase() },
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (h.status == "tersedia") Color(0xFF2E7D32) else Color(0xFFC62828)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun formatRupiah(harga: Int): String =
    "Rp " + NumberFormat.getNumberInstance(Locale("id", "ID")).format(harga)