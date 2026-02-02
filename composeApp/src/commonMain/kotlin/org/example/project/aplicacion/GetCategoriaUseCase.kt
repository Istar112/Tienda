package org.example.project.aplicacion

import org.example.project.modelo.Categoria
import org.example.project.modelo.ICategoriaRepository

class GetCategoriaUseCase(private val categoriaRepositorio: ICategoriaRepository) {
    suspend fun invoke(id: String): Categoria?{
        return categoriaRepositorio.findById(id)
    }
}