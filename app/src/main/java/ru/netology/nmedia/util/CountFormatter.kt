package ru.netology.nmedia.util

fun formatCount(count: Int): String = when {
    count < 1_000 -> count.toString()
    count < 10_000 -> shorten(count, 1_000, "K")
    count < 1_000_000 -> "${count / 1_000}K"
    else -> shorten(count, 1_000_000, "M")
}

private fun shorten(count: Int, divider: Int, suffix: String): String {
    val whole = count / divider
    val tenth = count % divider / (divider / 10)
    return if (tenth == 0) "$whole$suffix" else "$whole.$tenth$suffix"
}