package com.example.kotlincoroutineexamples.flow.operators

import com.example.kotlincoroutineexamples.sharedFlow.getTemperatures
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.runBlocking

fun main(): Unit = runBlocking {
    val temps = getTemperatures()
    temps
        .take(5)
        .onCompletion { cause ->
            if(cause != null) {
                println("An error occurred! $cause")
            } else {
                println("Completed")
            }
        }
        .collect {
            println(it)
        }
}