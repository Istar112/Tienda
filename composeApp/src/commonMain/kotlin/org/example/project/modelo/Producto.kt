package org.example.project.modelo

import kotlinx.serialization.Serializable;

@Serializable
data class Producto(
    var id: String?,
    var nombre: String,
    var descripcion: String,
    var categoriaId: String,
    var precio: Double,
    var activo: Boolean = false,

    ) {


    override fun toString(): String {
        return "Producto(id=$id, nombre='$nombre', precio=$precio, activo=$activo)"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Producto) return false
        return id == other.id
    }

    override fun hashCode(): Int {
        return id?.hashCode() ?: 0
    }

    companion object
}