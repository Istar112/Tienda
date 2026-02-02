package org.example.project.di

import org.example.project.aplicacion.GetAllCategoriaUseCase
import org.koin.dsl.module

val moduloAplicacion = module{
    //casos de uso
    factory { GetAllCategoriaUseCase(get()) }
}