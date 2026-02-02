package org.example.project.aplicacion

import org.example.project.infraestructura.RestCategoriaRepositorio
import org.example.project.modelo.Categoria
import org.example.project.modelo.ICategoriaRepository

class GetAllCategoriaUseCase(private val categoriaRepositorio: ICategoriaRepository) {
    suspend fun invoke(): MutableList<Categoria>{
        return categoriaRepositorio.all()
    }
}