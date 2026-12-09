package br.com.netodigital.model

data class Message(
    val content: String,
    val isFromUser: Boolean,
    val isLoading: Boolean = false
)
