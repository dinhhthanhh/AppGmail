package com.example.gmail

data class Email(
    val sender: String,
    val subject: String,
    val preview: String,
    val time: String,
    val isStarred: Boolean = false
) {
    fun getInitial(): String {
        return sender.first().uppercase()
    }
}