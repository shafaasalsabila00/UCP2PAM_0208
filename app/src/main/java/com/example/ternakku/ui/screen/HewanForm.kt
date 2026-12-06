package com.example.ternakku.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.model.HewanRequest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HewanForm(
    initial: Hewan? = null,
    loading: Boolean,
    error: String?,
    submitLabel: String,
    onSubmit: (HewanRequest) -> Unit
) {
    var nama by remember(initial) { mutableStateOf(initial?.nama ?: "") }
    var jenis by remember(initial) { mutableStateOf(initial?.jenis ?: "") }
    var tgl by remember(initial) { mutableStateOf(initial?.tanggal_lahir ?: "") }
    var harga by remember(initial) { mutableStateOf(initial?.harga?.toString() ?: "") }
    var status by remember(initial) { mutableStateOf(initial?.status ?: "tersedia") }
    var expanded by remember { mutableStateOf(false) }

    var namaErr by remember { mutableStateOf<String?>(null) }
    var jenisErr by remember { mutableStateOf<String?>(null) }
    var hargaErr by remember { mutableStateOf<String?>(null) }

    Column(
        Modifier.padding(16.dp).verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            nama, { nama = it; namaErr = null }, label = { Text("Nama") },
            isError = namaErr != null,
            supportingText = { namaErr?.let { Text(it) } },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            jenis, { jenis = it; jenisErr = null }, label = { Text("Jenis") },
            isError = jenisErr != null,
            supportingText = { jenisErr?.let { Text(it) } },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            tgl, { tgl = it }, label = { Text("Tanggal Lahir (yyyy-MM-dd)") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            harga, { harga = it.filter(Char::isDigit); hargaErr = null }, label = { Text("Harga") },
            isError = hargaErr != null,
            supportingText = { hargaErr?.let { Text(it) } },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        ExposedDropdownMenuBox(expanded, { expanded = it }) {
            OutlinedTextField(
                status, {}, readOnly = true, label = { Text("Status") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(expanded, { expanded = false }) {
                listOf("tersedia", "terjual").forEach {
                    DropdownMenuItem(text = { Text(it) }, onClick = { status = it; expanded = false })
                }
            }
        }

        error?.let { Text(it, color = MaterialTheme.colorScheme.error) }

        Button(
            enabled = !loading,
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                namaErr = if (nama.isBlank()) "Nama wajib diisi" else null
                jenisErr = if (jenis.isBlank()) "Jenis wajib diisi" else null
                val h = harga.toIntOrNull()
                hargaErr = when {
                    harga.isBlank() -> "Harga wajib diisi"
                    h == null -> "Harga harus berupa angka valid"
                    h <= 0 -> "Harga harus lebih dari 0"
                    else -> null
                }
                if (namaErr == null && jenisErr == null && hargaErr == null) {
                    onSubmit(HewanRequest(nama.trim(), jenis.trim(), tgl.ifBlank { null }, h!!, status))
                }
            }
        ) { Text(if (loading) "Menyimpan..." else submitLabel) }
    }
}