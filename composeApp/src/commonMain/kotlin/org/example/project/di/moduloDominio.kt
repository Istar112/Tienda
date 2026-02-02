package org.example.project.di

import org.example.project.infraestructura.RestCategoriaRepositorio
import org.example.project.modelo.ICategoriaRepository

val moduloDominio = module{
    //repositorios
    single<ICategoriaRepository>{ RestCategoriaRepositorio("https://localhost:8080/categorias",get ()) }
}