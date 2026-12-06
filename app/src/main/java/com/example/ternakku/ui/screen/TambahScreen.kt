package com.example.ternakku.ui.screen

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.data.local.SessionManager
import com.example.ternakku.ui.viewmodel.HewanViewModel
import com.example.ternakku.ui.viewmodel.HewanViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TambahScreen(
    onBack: () -> Unit,
    vm: HewanViewModel = viewModel(
        factory = HewanViewModelFactory(SessionManager(LocalContext.current))
    )
) {
    val context = LocalContext.current

    Scaffold(topBar = {
        TopAppBar(
            title = { Text("Tambah Hewan") },
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Kembali") } }
        )
    }) { pad ->
        Box(Modifier.padding(pad)) {
            HewanForm(null, vm.loading, vm.error, "Simpan") { req ->
                vm.create(req) {
                    Toast.makeText(context, "Data berhasil ditambahkan!", Toast.LENGTH_SHORT).show()
                    onBack()
                }
            }
        }
    }
}