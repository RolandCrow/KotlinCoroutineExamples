package com.example.kotlincoroutineexamples.launch

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() {
    runBlocking {
        println("Doing some work")
        launch(Dispatchers.Default) {
            println("Doing some background work")
        }
    }
}