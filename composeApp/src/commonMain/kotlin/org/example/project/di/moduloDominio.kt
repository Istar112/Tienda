package org.example.project.di

import org.example.project.infraestructura.RestCategoriaRepositorio
import org.example.project.infraestructura.RestProductoRepositorio
import org.example.project.modelo.ICategoriaRepository
import org.example.project.modelo.IProductoRepository
import org.koin.dsl.module

val moduloDominio = module {
    // repositorios
    single<ICategoriaRepository> { RestCategoriaRepositorio("http://localhost:8080/categorias", get()) }
    single<IProductoRepository> { RestProductoRepositorio("http://localhost:8080/productos", get()) }
}