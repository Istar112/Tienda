package org.example.project.modelo

interface ICategoriaRepository {
    suspend fun all(): MutableList<Categoria>
    suspend fun update(item: Categoria)
    suspend fun create(item: Categoria)
    suspend fun delete(item: Categoria?)
    suspend fun delete(id: String)
    suspend fun findById(id: String): Categoria?
    suspend fun existsById(id: String): Boolean
}