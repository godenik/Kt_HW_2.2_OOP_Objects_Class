data class Likes(var count: Int)
data class Post(
    val id: Int,
    val ownerId: Int,
    val fromId: Int?,
    val date: Long = System.currentTimeMillis(),
    val text: String,
    val likes: Likes = Likes(0)

)

object WallService {
    private var posts = emptyArray<Post>()
    private var lastId = 0
    fun add(post: Post): Post {
        posts += post.copy(id = ++lastId, likes = post.likes.copy())
        return posts.last()

    }


    fun clear() {
        posts = emptyArray()
        lastId = 0
    }

    fun update(post: Post): Boolean {
        for ((index, p) in posts.withIndex()) {
            if (p.id == post.id) {
                posts[index] = post
                return true
            }
        }
        return false
    }

    fun printPost() {
        for (post in posts) {
            println("Post id: #${post.id}")
            println("Owner: ${post.ownerId}")
            println("From: ${post.fromId ?: "unknow" }")
            println("Date: ${post.date}")
            println("Text: ${post.text}")
            println("Likes: ${post.likes}")
            println()

        }

    }

}

fun main() {
    val likes = Likes(10)
    WallService.add(Post(id = 1, ownerId = 22, fromId = null, text = "Hello", likes = likes))
    WallService.add(Post(id = 1, ownerId = 22, fromId = 33, text = "How are you?"))
    WallService.add(Post(3,33,22, text = "Empty"))
    WallService.update(Post(3,33,22, text = "Bye"))
    WallService.printPost()



}