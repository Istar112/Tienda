package org.example.project.vista

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.example.project.aplicacion.GetAllProductoUseCase
import org.example.project.modelo.Producto

class ProductoViewModel(getAllProductoUseCase: GetAllProductoUseCase) : ViewModel() {
    private val _items = MutableStateFlow<List<Producto>>(emptyList())
    val items = _items.asStateFlow()

    init {
        viewModelScope.launch {
            withContext(IODispatchers.io) {
                _items.value = getAllProductoUseCase.invoke()
            }
        }
    }
}
