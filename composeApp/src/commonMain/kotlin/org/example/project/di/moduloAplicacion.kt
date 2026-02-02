package org.example.project.di

import org.koin.dsl.module
import org.example.project.aplicacion.AddCategoriaUseCase
import org.example.project.aplicacion.DeleteCategoriaUseCase
import org.example.project.aplicacion.GetAllCategoriaUseCase
import org.example.project.aplicacion.GetCategoriaUseCase
import org.example.project.aplicacion.UpdateCategoriaUseCase
import org.example.project.aplicacion.AddProductoUseCase
import org.example.project.aplicacion.DeleteProductoUseCase
import org.example.project.aplicacion.GetAllProductoUseCase
import org.example.project.aplicacion.GetProductoUseCase
import org.example.project.aplicacion.UpdateProductoUseCase

val moduloAplicacion = module {
    //casos de uso
    factory { GetAllCategoriaUseCase(get()) }
    factory { GetCategoriaUseCase(get()) }
    factory { AddCategoriaUseCase(get()) }
    factory { UpdateCategoriaUseCase(get()) }
    factory { DeleteCategoriaUseCase(get()) }
    factory { GetAllProductoUseCase(get()) }
    factory { GetProductoUseCase(get()) }
    factory { AddProductoUseCase(get()) }
    factory { UpdateProductoUseCase(get()) }
    factory { DeleteProductoUseCase(get()) }
}