package org.example.project.aplicacion

import org.example.project.modelo.IProductoRepository

class DeleteProductoUseCase(private val productoRepositorio: IProductoRepository) {
    suspend fun invoke(id: String) {
        productoRepositorio.delete(id)
    }
}