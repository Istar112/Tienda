package org.example.project.aplicacion

import org.example.project.modelo.IProductoRepository
import org.example.project.modelo.Producto

class GetAllProductoUseCase(private val productoRepositorio: IProductoRepository) {
    suspend fun invoke(): MutableList<Producto>{
        return productoRepositorio.all()
    }
}