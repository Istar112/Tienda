package org.example.project.infraestructura

import org.example.project.modelo.ICategoriaRepository
import org.example.project.modelo.Categoria
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class RestCategoriaRepositorio(private val url:String, private val _client: HttpClient): ICategoriaRepository {

    override suspend fun all(): MutableList<Categoria> {
        val request = this._client.get(url)
        //obtiene el body (json), serializa y devuelve una lista de objetos
        val items: MutableList<Categoria> = request.body()
        return items
    }

    override suspend fun update(item: Categoria) {
        _client.put("$url/${item.id}") {
            contentType(ContentType.Application.Json)
            setBody(item)
        }
    }

    override suspend fun create(item: Categoria) {
        _client.post(url) {
            contentType(ContentType.Application.Json)
            setBody(item)
        }
    }

    override suspend fun delete(item: Categoria?) {
        if (item == null) return
        item.id?.let { delete(it) }
    }

    override suspend fun delete(id: String) {
        _client.delete("$url/$id")    }

    override suspend fun findById(id: String): Categoria? {
        TODO("Not yet implemented")
    }

    override suspend fun existsById(id: String): Boolean {
        TODO("Not yet implemented")
    }

}