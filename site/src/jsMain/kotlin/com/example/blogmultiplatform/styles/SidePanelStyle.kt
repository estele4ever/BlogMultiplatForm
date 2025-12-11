package com.example.blogmultiplatform.styles

import com.example.blogmultiplatform.models.Theme
import com.example.blogmultiplatform.util.Id
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.color
import com.varabyte.kobweb.compose.ui.modifiers.transform
import com.varabyte.kobweb.compose.ui.modifiers.transition
import com.varabyte.kobweb.compose.ui.modifiers.width
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.css.TransitionProperty
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.selectors.*
import org.jetbrains.compose.web.ExperimentalComposeWebApi
import org.jetbrains.compose.web.css.*


val NavigationItemStyle = CssStyle {
    cssRule(" > #${Id.svgParent} > #${Id.vectorIcon}"){
        Modifier
            .transition(Transition.of(property = TransitionProperty.All, duration = 300.ms))
            .styleModifier{
                property("stroke",Theme.White.hex)
            }
    }
    cssRule(":hover > #${Id.svgParent} > #${Id.vectorIcon}"){
        Modifier
            .styleModifier{
                property("stroke",Theme.Primary.hex)
            }
    }
    cssRule(" > #navigationText"){
        Modifier
            .transition(Transition.of(property = TransitionProperty.All, duration = 300.ms))
            .color(Theme.White.rgb)
    }
    cssRule(":hover > #${Id.navigationText}"){
        Modifier
            .color(Theme.Primary.rgb)
    }
}