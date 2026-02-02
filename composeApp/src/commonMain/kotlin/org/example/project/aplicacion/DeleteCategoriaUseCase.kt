package org.example.project.aplicacion

import org.example.project.modelo.ICategoriaRepository

class DeleteCategoriaUseCase(private val categoriaRepositorio: ICategoriaRepository) {
    suspend fun invoke(id: String) {
        categoriaRepositorio.delete(id)
    }
}