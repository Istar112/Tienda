package org.example.project.infraestructura

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.*
import io.ktor.http.*
import org.example.project.modelo.Categoria
import org.example.project.modelo.ICategoriaRepository
import org.example.project.modelo.IProductoRepository
import org.example.project.modelo.Producto

class RestProductoRepositorio(private val url:String, private val _client: HttpClient): IProductoRepository {

    override suspend fun all(): MutableList<Producto> {
        val request = this._client.get(url)
        //obtiene el body (json), serializa y devuelve una lista de objetos
        val items: MutableList<Producto> = request.body()
        return items
    }

    override suspend fun update(item: Producto) {
        _client.put("$url/${item.id}") {
            contentType(ContentType.Application.Json)
            setBody(item)
        }
    }

    override suspend fun create(item: Producto) {
        _client.post(url) {
            contentType(ContentType.Application.Json)
            setBody(item)
        }
    }

    override suspend fun delete(item: Producto?) {
        if (item == null) return
        item.id?.let { delete(it) }
    }

    override suspend fun delete(id: String) {
        _client.delete("$url/$id")
    }

    override suspend fun findById(id: String): Producto? {
        TODO("Not yet implemented")
    }

    override suspend fun existsById(id: String): Boolean {
        TODO("Not yet implemented")
    }


}