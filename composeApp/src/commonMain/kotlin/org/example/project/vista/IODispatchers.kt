package org.example.project.vista

import kotlinx.coroutines.CoroutineDispatcher

expect object IODispatchers {
    val io: CoroutineDispatcher
}