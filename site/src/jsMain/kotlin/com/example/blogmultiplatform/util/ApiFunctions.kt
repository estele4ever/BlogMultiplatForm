package com.example.blogmultiplatform.util

import com.example.blogmultiplatform.models.User
import com.example.blogmultiplatform.models.UserWithoutPassword
import com.varabyte.kobweb.browser.api
import kotlinx.browser.window
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json

suspend fun checkedUserExistence(user: User): UserWithoutPassword? {
    return try {
        val result = window.api.tryPost(
            apiPath = "usercheck",
            body = Json.encodeToString(user).encodeToByteArray()
        )
        Json.decodeFromString<UserWithoutPassword>(result.toString())
    }catch (e: Exception){
        println(e.message)
        null
    }
}

suspend fun CheckUserId(id: String): Boolean{
    return try {
        val result = window.api.tryPost(
            apiPath = "checkeduserid",
            body = Json.encodeToString(id).encodeToByteArray()
        )
        Json.decodeFromString<Boolean>(result.toString())
    }catch (e: Exception){
        println(e.message.toString())
        false
    }
}