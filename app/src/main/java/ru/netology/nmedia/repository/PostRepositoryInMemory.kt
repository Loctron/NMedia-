package ru.netology.nmedia.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import ru.netology.nmedia.dto.Post

class PostRepositoryInMemory: PostRepository {

    private var post = Post(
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

    private val data = MutableLiveData(post)

    override fun get(): LiveData<Post> = data

    override fun like() {
       post = post.copy(
           likedByMe = !post.likedByMe,
           countLiked = if (post.likedByMe) post.countLiked - 1 else post.countLiked + 1
       )

        data.value = post
    }

    override fun share() {
        post = post.copy(
            countShared = post.countShared + 1
        )

        data.value = post
    }
}