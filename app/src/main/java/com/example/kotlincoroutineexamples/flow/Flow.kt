package com.example.kotlincoroutineexamples.flow

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

val letters = flow {
    println("Emitting A!")
    emit("A")
    delay(200.milliseconds)
    println("Emitting B!")
    emit("B")
}

fun main() = runBlocking {
    letters.collect {
        println("Collecting $it")
        delay(500.milliseconds)
    }
}