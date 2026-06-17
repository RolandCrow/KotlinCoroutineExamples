package com.example.kotlincoroutineexamples.scope

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

class ComponentWithScope(dispatcher: CoroutineDispatcher = Dispatchers.Default) {
    private val scope = CoroutineScope(dispatcher+ SupervisorJob())

    fun start() {
        println("Starting")
        scope.launch {
            while (true) {
                delay(500.milliseconds)
                println("Component working!")
            }
        }
        scope.launch {
            println("Doing one task")
            delay(500.milliseconds)
            println("Task done!")
        }
    }

    fun stop() {
        println("Stopping")
        scope.cancel()
    }
}

fun main() = runBlocking {
    val c = ComponentWithScope()
    c.start()
    Thread.sleep(2000)
    c.stop()
}