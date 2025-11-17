package com.zatswahm.quotify.model

import kotlinx.serialization.Serializable

@Serializable
data class Quote(
    val id: String,
    val content: String,
    val author: String,
    val category: String
)

