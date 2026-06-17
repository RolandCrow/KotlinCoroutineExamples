package com.example.kotlincoroutineexamples.cancel

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import java.lang.AutoCloseable
import kotlin.time.Duration.Companion.milliseconds

class DatabaseConnection: AutoCloseable {
    fun write(s: String) = println(s)
    override fun close() {
        println("Closing!")
    }
}

fun main() {
    runBlocking {
        val dbTask = launch {
            DatabaseConnection().use {
                delay(500.milliseconds)
                it.write("I love coroutine")
            }

        }
        delay(200.milliseconds)
        dbTask.cancel()
    }
    println("I leaked a resources")
}