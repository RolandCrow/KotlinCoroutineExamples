package com.example.kotlincoroutineexamples.exceptions

import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

@OptIn(DelicateCoroutinesApi::class)
fun main() = runBlocking {
    val launchJob = GlobalScope.launch {
        println("First exception")
        throw IndexOutOfBoundsException()
    }
    launchJob.join()
    println("Second exception")

    val deferred = GlobalScope.async {
      println("Third exception")
      throw ArithmeticException()
    }

    try {
        deferred.await()
    } catch (e: Exception) {
        println("Caught ${e.javaClass.simpleName}")
    }
}