package ru.netology.nmedia.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import ru.netology.nmedia.dto.Post

class PostRepositoryInMemoryImpl : PostRepository {
    private var nextId = 1L
    private var posts = listOf(
        Post(
            id = nextId++,
            author = "Нетология. Университет интернет-профессий будущего",
            content = "Освоение новой профессии — это не только открывающиеся возможности и перспективы, " +
                    "но и настоящий вызов самому себе.\n\n" +
                    "Приходится выходить из зоны комфорта и перестраивать привычный образ жизни: " +
                    "менять распорядок дня, искать время для занятий, быть готовым к возможным неудачам в начале пути.\n\n" +
                    "В блоге рассказали, как избежать стресса на курсах профпереподготовки →\n" +
                    "http://netolo.gy/fPD",
            published = "23 сентября в 10:12",
            countLiked = 90,
            likedByMe = false,
            countShared = 23,
            countViews = 3412
        ),
        Post(
            id = nextId++,
            author = "Нетология. Университет интернет-профессий будущего",
            content = "Делиться впечатлениями о любимых фильмах легко.\n\n" +
                    "А что если рассказать так, чтобы все заскучали \uD83D\uDE34",
            published = "22 сентября в 10:14",
            countLiked = 80,
            likedByMe = false,
            countViews = 6424,
            countShared = 46
        ),
        Post(
            id = nextId++,
            author = "Нетология. Университет интернет-профессий будущего",
            content = "Таймбоксинг — отличный способ навести порядок в своём календаре " +
                    "и разобраться с делами, которые долго откладывали на потом.\n\n" +
                    "Его главный принцип — на каждое дело заранее выделяется определённый отрезок времени. " +
                    "В это время вы работаете только над одной задачей, не переключаясь на другие.\n\n" +
                    "Собрали советы, которые помогут внедрить таймбоксинг \uD83D\uDC47\uD83C\uDFFB",
            published = "22 сентября в 10:12",
            countLiked = 70,
            likedByMe = false,
            countShared = 21,
            countViews = 1234
        ),
        Post(
            id = nextId++,
            author = "Нетология. Университет интернет-профессий будущего",
            content = "\uD83D\uDE80 24 сентября стартует новый поток бесплатного курса " +
                    "«Диджитал-старт: первый шаг к востребованной профессии»\n\n" +
                    "За две недели вы попробуете себя в разных профессиях " +
                    "и определите, что подходит именно вам →\n" +
                    "http://netolo.gy/fQ",
            published = "21 сентября в 10:12",
            countLiked = 60,
            likedByMe = false,
            countViews = 2144,
            countShared = 54
        ),
        Post(
            id = nextId++,
            author = "Нетология. Университет интернет-профессий будущего",
            content = "Диджитал давно стал частью нашей жизни.\n\n" +
                    "Мы общаемся в социальных сетях и мессенджерах, заказываем еду, такси " +
                    "и оплачиваем счета через приложения.",
            published = "20 сентября в 10:14",
            countLiked = 50,
            likedByMe = false,
            countShared = 12,
            countViews = 567
        ),
        Post(
            id = nextId++,
            author = "Нетология. Университет интернет-профессий будущего",
            content = "Большая афиша мероприятий осени \uD83D\uDE09\n\n" +
                    "Конференции, выставки и хакатоны для жителей Москвы, Ульяновска и Новосибирска.",
            published = "19 сентября в 14:12",
            countLiked = 40,
            likedByMe = false,
            countViews = 897,
            countShared = 20
        ),
        Post(
            id = nextId++,
            author = "Нетология. Университет интернет-профессий будущего",
            content = "Языков программирования много, и выбрать какой-то один бывает нелегко.\n\n" +
                    "Собрали подборку статей, которая поможет вам начать, " +
                    "если вы остановили свой выбор на JavaScript.",
            published = "19 сентября в 10:24",
            countLiked = 30,
            likedByMe = false,
            countShared = 11,
            countViews = 452
        ),
        Post(
            id = nextId++,
            author = "Нетология. Университет интернет-профессий будущего",
            content = "Знаний хватит на всех \uD83D\uDC47\n\n" +
                    "На следующей неделе разбираемся с разработкой мобильных приложений, " +
                    "учимся рассказывать истории и составлять PR-стратегию прямо на бесплатных занятиях.",
            published = "18 сентября в 10:12",
            countLiked = 20,
            likedByMe = false,
            countViews = 765,
            countShared = 22
        ),
        Post(
            id = nextId++,
            author = "Нетология. Университет интернет-профессий будущего",
            content = "Привет, это новая Нетология!\n\n" +
                    "Когда-то Нетология начиналась с интенсивов по онлайн-маркетингу. " +
                    "Затем появились курсы по дизайну, разработке, аналитике и управлению. " +
                    "Мы растём сами и помогаем расти студентам: от новичков до уверенных профессионалов.\n\n" +
                    "Но самое важное остаётся с нами: мы верим, что в каждом уже есть сила, " +
                    "которая заставляет хотеть больше, целиться выше, бежать быстрее.\n\n" +
                    "Наша миссия — помочь встать на путь роста и начать цепочку перемен →\n" +
                    "http://netolo.gy/fyb",
            published = "21 мая в 18:36",
            countLiked = 10,
            likedByMe = false,
            countShared = 2,
            countViews = 132
        )
    )

    private val data = MutableLiveData(posts)

    override fun getAll(): LiveData<List<Post>> = data

    override fun likeById(id: Long) {
        posts = posts.map {
            if (it.id != id) it else it.copy(likedByMe = !it.likedByMe, countLiked = if (it.likedByMe) it.countLiked - 1 else it.countLiked + 1)
        }
        data.value = posts
    }

    override fun shareById(id: Long) {
        posts = posts.map {
            if (it.id != id) it else it.copy(countShared = it.countShared + 1)
        }
        data.value = posts
    }

    override fun removeById(id: Long) {
        posts = posts.filter { it.id != id }
        data.value = posts
    }

    override fun save(post: Post) {
        if (post.id == 0L) {
            posts = listOf(post.copy(id = nextId++, author = "Me", published = "Now")) + posts
            data.value = posts
        } else {
            posts = posts.map {
                if (it.id != post.id) it else it.copy(content = post.content)
            }
        }
        data.value = posts
    }
}