package ru.netology.nmedia.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.netology.nmedia.R
import ru.netology.nmedia.databinding.ActivityMainBinding
import ru.netology.nmedia.databinding.CardPostBinding
import ru.netology.nmedia.util.formatCount
import ru.netology.nmedia.viewmodel.PostViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: PostViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val postBinding = CardPostBinding.inflate(layoutInflater, binding.root, true)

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

        with(postBinding) {
            likeIcon.setOnClickListener { viewModel.like() }
            shareIcon.setOnClickListener { viewModel.share() }

            viewModel.data.observe(this@MainActivity) { post ->
                avatar.setImageResource(R.drawable.ic_netology_48dp)
                author.text = post.author
                published.text = post.published
                content.text = post.content
                likeIcon.setImageResource(
                    if (post.likedByMe) R.drawable.ic_liked_24dp
                    else R.drawable.ic_like_24dp
                )
                likeCount.text = formatCount(post.countLiked)
                shareCount.text = formatCount(post.countShared)
                viewsCount.text = formatCount(post.countViews)
            }
        }
    }
}