package com.example.kotlincoroutineexamples.cancel

import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

fun main() {
    runBlocking {
        val launchJob = launch {
            println("I'm launched")
            delay(1000.milliseconds)
            println("I'm done!")
        }
        val asyncDeferred = async {
            println("I'm async")
            delay(1000.milliseconds)
            println("I'm done!")
        }
        delay(200.milliseconds)
        launchJob.cancel()
        asyncDeferred.cancel()
    }
}