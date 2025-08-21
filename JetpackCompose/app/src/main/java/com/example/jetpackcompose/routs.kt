package com.example.jetpackcompose

import kotlinx.serialization.Serializable

sealed class routs {
    @Serializable
    object Login
    @Serializable
    data class  Details(
        val name : String,
        val email : String
    )
}