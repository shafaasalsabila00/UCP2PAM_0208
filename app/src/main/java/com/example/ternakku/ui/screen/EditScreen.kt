package com.example.ternakku.ui.screen

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.data.local.SessionManager
import com.example.ternakku.ui.viewmodel.HewanViewModel
import com.example.ternakku.ui.viewmodel.HewanViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditScreen(
    id: Int,
    onBack: () -> Unit,
    vm: HewanViewModel = viewModel(
        factory = HewanViewModelFactory(SessionManager(LocalContext.current))
    )
) {
    val context = LocalContext.current
    LaunchedEffect(id) { vm.loadDetail(id) }

    Scaffold(topBar = {
        TopAppBar(
            title = { Text("Edit Hewan") },
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Kembali") } }
        )
    }) { pad ->
        Box(Modifier.padding(pad)) {
            val h = vm.detail
            if (h != null && h.id == id) {
                HewanForm(h, vm.loading, vm.error, "Update") { req ->
                    vm.update(id, req) {
                        Toast.makeText(context, "Update berhasil", Toast.LENGTH_SHORT).show()
                        onBack()
                    }
                }
            } else if (vm.loading) {
                CircularProgressIndicator(Modifier.align(Alignment.Center))
            } else {
                vm.error?.let { Text(it, Modifier.align(Alignment.Center)) }
            }
        }
    }
}