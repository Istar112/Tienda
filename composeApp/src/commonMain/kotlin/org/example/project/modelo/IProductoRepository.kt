package org.example.project.modelo

interface IProductoRepository {
    fun all(): MutableList<Producto>
    fun update(item: Producto)
    fun create(item: Producto)
    fun delete(item: Producto?)
    fun delete(id: String)
    fun findById(id: String): Producto?
    fun existsById(id: String): Boolean
}