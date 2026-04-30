package com.example.kotlincoroutineexamples.contextprovider.context

import kotlin.coroutines.CoroutineContext

interface CoroutineContextProvider {
    fun context(): CoroutineContext
}