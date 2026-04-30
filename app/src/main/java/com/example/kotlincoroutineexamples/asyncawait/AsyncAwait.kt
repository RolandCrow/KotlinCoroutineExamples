package com.example.kotlincoroutineexamples.asyncawait

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.io.File

fun main() {
    val scope = CustomScope()
    val userId = 992

    scope.launch {
        println("Finding user")
        val userDeferred = getUserByIdFromNetwork(userId,scope)
        val usersFromFileDeferred = readUsersFromFile("user.txt",scope)
        val userStoredInFile = checkUserExists(
            userDeferred.await(), usersFromFileDeferred.await()
        )

        if(userStoredInFile) {
            println("User found in file")
        }
    }

    scope.cancel()
}

private fun getUserByIdFromNetwork(userId: Int, scope: CoroutineScope) =
    scope.async {
        println("Retrieving user from network")
        delay(3000)
        println("Still in the coroutine")
        User(userId,"Filip","Babic")
    }

private fun readUsersFromFile(filePath: String, scope: CoroutineScope) =
    scope.async {
        println("Reading the file of users")
        delay(1000)

        File(filePath)
            .readLines()
            .asSequence()
            .filter { it.isNotEmpty() }
            .map {
                val data = it.split(" ")
                if(data.size == 3) data else emptyList()
            }
            .filter {
                it.isNotEmpty()
            }
            .map {
                val userId = it[0].toInt()
                val name = it[1]
                val lastName = it[2]

                User(userId,name,lastName)
            }
            .toList()
    }

private fun checkUserExists(user: User, users: List<User>) : Boolean {
    return user in users
}