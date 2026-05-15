package com.example.yantra.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yantra.model.Machinery
import com.example.yantra.repository.MachineryRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: MachineryRepository = MachineryRepository()) : ViewModel() {
    private val _machineryList = MutableStateFlow<List<Machinery>>(emptyList())
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    val machineryList: StateFlow<List<Machinery>> = combine(
        _machineryList, _searchQuery, _selectedCategory
    ) { list, query, category ->
        list.filter {
            (category == "All" || it.category == category) &&
            (it.name.contains(query, ignoreCase = true) || it.category.contains(query, ignoreCase = true))
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun updateCategory(category: String) {
        _selectedCategory.value = category
    }

    init {
        loadMachinery()
    }

    private fun loadMachinery() {
        viewModelScope.launch {
            repository.getNearbyMachinery().collect { list ->
                _machineryList.value = list
                _isLoading.value = false
            }
        }
    }
}
