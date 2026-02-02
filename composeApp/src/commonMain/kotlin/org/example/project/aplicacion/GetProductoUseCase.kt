package org.example.project.aplicacion

import org.example.project.modelo.IProductoRepository
import org.example.project.modelo.Producto

class GetProductoUseCase(private val productoRepositorio: IProductoRepository) {
    suspend fun invoke(id: String): Producto?{
        return productoRepositorio.findById(id)
    }
}