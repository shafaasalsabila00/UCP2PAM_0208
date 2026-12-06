package com.example.ternakku.ui.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.local.SessionManager
import com.example.ternakku.data.model.*
import com.example.ternakku.data.repository.HewanRepository
import com.example.ternakku.data.model.HewanRequest
import kotlinx.coroutines.launch

import androidx.lifecycle.ViewModelProvider

class HewanViewModel(sessionManager: SessionManager) : ViewModel() {
    private val repo = HewanRepository(sessionManager)

    var list by mutableStateOf<List<Hewan>>(emptyList()); private set
    var detail by mutableStateOf<Hewan?>(null); private set
    var loading by mutableStateOf(false); private set
    var error by mutableStateOf<String?>(null)

    var query by mutableStateOf("")

    val filteredList: List<Hewan>
        get() = if (query.isBlank()) list
        else list.filter {
            it.nama.contains(query, ignoreCase = true) ||
                    it.jenis.contains(query, ignoreCase = true)
        }

    fun loadList() = viewModelScope.launch {
        loading = true; error = null
        repo.getAll().onSuccess { list = it }.onFailure { error = it.message }
        loading = false
    }

    fun loadDetail(id: Int) = viewModelScope.launch {
        loading = true; error = null
        repo.getById(id).onSuccess { detail = it }.onFailure { error = it.message }
        loading = false
    }

    fun create(req: HewanRequest, onDone: () -> Unit) = viewModelScope.launch {
        loading = true; error = null
        repo.create(req).onSuccess { onDone() }.onFailure { error = it.message }
        loading = false
    }

    fun update(id: Int, req: HewanRequest, onDone: () -> Unit) = viewModelScope.launch {
        loading = true; error = null
        repo.update(id, req).onSuccess { onDone() }.onFailure { error = it.message }
        loading = false
    }

    fun delete(id: Int, onDone: () -> Unit) = viewModelScope.launch {
        loading = true; error = null
        repo.delete(id).onSuccess { onDone() }.onFailure { error = it.message }
        loading = false
    }
}

class HewanViewModelFactory(private val sessionManager: SessionManager) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        HewanViewModel(sessionManager) as T
}