package org.example.project.aplicacion

import org.example.project.modelo.Categoria
import org.example.project.modelo.ICategoriaRepository

class AddCategoriaUseCase(private val categoriaRepositorio: ICategoriaRepository) {
    suspend fun invoke(item: Categoria) {
        categoriaRepositorio.create(item)
    }
}