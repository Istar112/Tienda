package org.example.project.di

import org.example.project.vista.CategoriaViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val moduloPresentacion = module {
    viewModel { CategoriaViewModel(get()) }
}