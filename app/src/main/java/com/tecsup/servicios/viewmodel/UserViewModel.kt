package com.tecsup.servicios.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tecsup.servicios.data.model.User
import com.tecsup.servicios.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

// Estados de la UI
sealed class UserUiState {
    object Loading : UserUiState()
    data class Success(val users: List<User>) : UserUiState()
    data class Error(val message: String) : UserUiState()
}

class UserViewModel : ViewModel() {

    private val repository = UserRepository()

    // 1. Lista de usuarios sin filtrar (se carga una sola vez)
    private val _originalUsers = MutableStateFlow<List<User>>(emptyList())

    // 2. Estado del texto de búsqueda
    private val _searchText = MutableStateFlow("")
    val searchText: StateFlow<String> = _searchText

    // 3. Estado de la UI final (lista filtrada o estados de carga/error)
    private val _uiState = MutableStateFlow<UserUiState>(UserUiState.Loading)
    val uiState: StateFlow<UserUiState> = _uiState

    init {
        // Lógica de combinación y filtrado: se ejecuta automáticamente con cada cambio.
        combine(_originalUsers, _searchText) { users, text ->
            val currentState = uiState.value

            if (users.isEmpty() && text.isBlank()) {
                // Mantiene el estado de carga/error si la lista original está vacía
                (currentState as? UserUiState.Error) ?: UserUiState.Loading
            } else {
                if (text.isBlank()) {
                    // Muestra la lista completa
                    UserUiState.Success(users)
                } else {
                    // Filtra por nombre, username o email (BÚSQUEDA)
                    val filteredUsers = users.filter { user ->
                        val lowerCaseText = text.lowercase()
                        user.name.lowercase().contains(lowerCaseText) ||
                                user.username.lowercase().contains(lowerCaseText) ||
                                user.email.lowercase().contains(lowerCaseText)
                    }
                    UserUiState.Success(filteredUsers)
                }
            }
        }
            .onEach { newState ->
                // Actualiza el StateFlow que la UI está observando
                _uiState.value = newState
            }
            .launchIn(viewModelScope) // Lanza la recolección en el scope

        loadUsers()
    }

    fun loadUsers() {
        viewModelScope.launch {
            if (_originalUsers.value.isEmpty()) {
                _uiState.value = UserUiState.Loading
            }

            try {
                val users = repository.getUsers()
                _originalUsers.value = users // Guardamos la lista original
            } catch (e: Exception) {
                _uiState.value = UserUiState.Error(
                    e.message ?: "Error desconocido al cargar usuarios"
                )
                _originalUsers.value = emptyList() // Limpia la lista al fallar
            }
        }
    }

    fun updateSearchText(newText: String) {
        _searchText.value = newText
    }
}