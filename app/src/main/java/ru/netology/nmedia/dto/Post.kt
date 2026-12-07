package ru.netology.nmedia.dto

data class Post(
    val id: Long,
    val author: String,
    val published: String,
    val content: String,
    val likedByMe: Boolean,
    val countLiked: Int,
    val countViews: Int,
    val countShared: Int
)
