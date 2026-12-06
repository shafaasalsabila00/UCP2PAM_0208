package com.example.ternakku.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.data.local.SessionManager
import com.example.ternakku.ui.viewmodel.HewanViewModel
import com.example.ternakku.ui.viewmodel.HewanViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    id: Int,
    onBack: () -> Unit,
    onEdit: (Int) -> Unit,
    vm: HewanViewModel = viewModel(
        factory = HewanViewModelFactory(SessionManager(LocalContext.current))
    )
) {
    var showDialog by remember { mutableStateOf(false) }
    LaunchedEffect(id) { vm.loadDetail(id) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail Hewan") },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Kembali") }
                }
            )
        }
    ) { pad ->
        Column(Modifier.padding(pad).padding(16.dp).fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            val h = vm.detail
            when {
                vm.loading && h == null -> CircularProgressIndicator()
                h != null && h.id == id -> {
                    Text("Nama: ${h.nama}")
                    Text("Jenis: ${h.jenis}")
                    Text("Tanggal Lahir: ${h.tanggal_lahir ?: "-"}")
                    Text("Harga: Rp ${h.harga}")
                    Text("Status: ${h.status}")
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = { onEdit(h.id) }, modifier = Modifier.fillMaxWidth()) { Text("Edit") }
                    OutlinedButton(onClick = { showDialog = true }, modifier = Modifier.fillMaxWidth()) { Text("Hapus") }
                }
            }
            vm.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Hapus data?") },
            text = { Text("Data hewan akan dihapus permanen.") },
            confirmButton = {
                TextButton(onClick = { showDialog = false; vm.delete(id) { onBack() } }) { Text("Hapus") }
            },
            dismissButton = { TextButton(onClick = { showDialog = false }) { Text("Batal") } }
        )
    }
}