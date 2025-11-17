package com.zatswahm.quotify.model

import kotlinx.serialization.Serializable

@Serializable
data class SelfNote(
    val id: String,
    val title: String,
    val body: String,
    val createdAt: Long = System.currentTimeMillis()
)

