package org.example.project.aplicacion

import org.example.project.modelo.IProductoRepository
import org.example.project.modelo.Producto

class UpdateProductoUseCase(private val productoRepositorio: IProductoRepository) {
    suspend fun invoke(item: Producto) {
        productoRepositorio.update(item)
    }
}