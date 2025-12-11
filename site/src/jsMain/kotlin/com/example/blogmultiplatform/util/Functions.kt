package com.example.blogmultiplatform.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.blogmultiplatform.navigation.Screen
import com.varabyte.kobweb.core.rememberPageContext
import kotlinx.browser.localStorage
import kotlinx.serialization.json.JsonNull.content
import org.w3c.dom.WindowLocalStorage
import kotlinx.browser.localStorage

@Composable
fun isUserLoggedIn(content: @Composable () -> Unit){

    val context = rememberPageContext()


// Méthode 1 : Via kotlinx.browser
    val remembered = remember {
        localStorage.getItem("remember")?.toBoolean() ?: false
    }

    val userId = remember {
        localStorage.getItem("userId") ?: ""
    }
    var userIdExists by remember{ mutableStateOf(false) }

    LaunchedEffect(key1 = Unit){
        userIdExists = if (!userId.isNullOrEmpty()) CheckUserId(id = userId) else false
        if(!(remembered && userIdExists)){
            context.router.navigateTo(Screen.AdminLogin.route)
        }
    }
    if (!remembered || !userIdExists){
        content()
    }else{
        println("Loading...")
    }

}

fun Logout(){
    localStorage.setItem("remember","false")
    localStorage.setItem("userId","")
    localStorage.setItem("username","")
}