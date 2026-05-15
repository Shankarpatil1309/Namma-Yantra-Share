package com.example.yantra.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yantra.model.Machinery
import com.example.yantra.repository.MachineryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MachineryViewModel(private val repository: MachineryRepository = MachineryRepository()) : ViewModel() {
    
    private val _selectedMachine = MutableStateFlow<Machinery?>(null)
    val selectedMachine: StateFlow<Machinery?> = _selectedMachine.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun loadMachine(id: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _selectedMachine.value = repository.getMachineById(id)
            _isLoading.value = false
        }
    }
}
