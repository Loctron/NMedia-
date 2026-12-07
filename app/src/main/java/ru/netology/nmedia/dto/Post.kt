package ru.netology.nmedia.dto

data class Post(
    val id: Long,
    val author: String,
    val published: String,
    val content: String,
    var likedByMe: Boolean,
    var countLiked: Int,
    var countViews: Int,
    var countShared: Int
)
