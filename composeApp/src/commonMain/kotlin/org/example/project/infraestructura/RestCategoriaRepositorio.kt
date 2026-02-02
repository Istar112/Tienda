package org.example.project.infraestructura

import org.example.project.modelo.ICategoriaRepository
import org.example.project.modelo.Categoria
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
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
        TODO("Not yet implemented")
    }

    override suspend fun create(item: Categoria) {
        TODO("Not yet implemented")
    }

    override suspend fun delete(item: Categoria?) {
        TODO("Not yet implemented")
    }

    override suspend fun delete(id: String) {
        TODO("Not yet implemented")
    }

    override suspend fun findById(id: String): Categoria? {
        TODO("Not yet implemented")
    }

    override suspend fun existsById(id: String): Boolean {
        TODO("Not yet implemented")
    }

}