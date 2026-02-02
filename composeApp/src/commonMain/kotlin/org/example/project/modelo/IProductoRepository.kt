package org.example.project.modelo

interface IProductoRepository {
    suspend fun all(): MutableList<Producto>
    suspend fun update(item: Producto)
    suspend fun create(item: Producto)
    suspend fun delete(item: Producto?)
    suspend fun delete(id: String)
    suspend fun findById(id: String): Producto?
    suspend fun existsById(id: String): Boolean
}