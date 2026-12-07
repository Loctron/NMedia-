package ru.netology.nmedia

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.netology.nmedia.databinding.ActivityMainBinding
import ru.netology.nmedia.databinding.CardPostBinding
import ru.netology.nmedia.dto.Post

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val binding: ActivityMainBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val post = Post(
            id = 1,
            author = "Нетология. Университет интернет-профессий будущего",
            published = "21 мая в 18:36",
            content = "Привет, это новая Нетология!\n\n" +
                    "Когда-то Нетология начиналась с интенсивов по онлайн-маркетингу. " +
                    "Затем появились курсы по дизайну, разработке, аналитике и управлению. " +
                    "Мы растём сами и помогаем расти студентам: от новичков до уверенных профессионалов.\n\n" +
                    "Но самое важное остаётся с нами: мы верим, что в каждом уже есть сила, " +
                    "которая заставляет хотеть больше, целиться выше, бежать быстрее.\n\n" +
                    "Наша миссия — помочь встать на путь роста и начать цепочку перемен →\n" +
                    "http://netolo.gy/fyb" ,
            likedByMe = false,
            countLiked = 999,
            countViews = 3000,
            countShared = 320
        )

        val postBinding = CardPostBinding.inflate(layoutInflater, binding.root, true)

        with(postBinding) {
            avatar.setImageResource(R.drawable.ic_netology_48dp)
            author.text = post.author
            published.text = post.published
            content.text = post.content

            fun render() {
                likeIcon.setImageResource(
                    if (post.likedByMe) R.drawable.ic_liked_24dp
                    else R.drawable.ic_like_24dp
                )
                likeCount.text = formatCount(post.countLiked)
                shareCount.text = formatCount(post.countShared)
                viewsCount.text = formatCount(post.countViews)
            }

            render()

            likeIcon.setOnClickListener {
                post.likedByMe = !post.likedByMe
                post.countLiked += if (post.likedByMe) 1 else -1
                render()
            }

            shareIcon.setOnClickListener {
                post.countShared++
                render()
            }
        }

        val padding = resources.getDimensionPixelSize(R.dimen.common_spacing)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left + padding,
                systemBars.top + padding,
                systemBars.right + padding,
                systemBars.bottom + padding
            )
            insets
        }
    }
}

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