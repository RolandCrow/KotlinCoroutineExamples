package com.example.kotlincoroutineexamples.scope

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.random.Random
import kotlin.time.Duration.Companion.milliseconds


suspend fun generateValue(): Int {
    delay(500.milliseconds)
    return Random.nextInt(0,10)
}

suspend fun computeSum() {
    println("Computing a sum...")
    val sum = coroutineScope {
        val a = async { generateValue() }
        val b = async { generateValue() }
        a.await() + b.await()
    }
    println("Sum is $sum")
}

fun main() = runBlocking {
    computeSum()
}