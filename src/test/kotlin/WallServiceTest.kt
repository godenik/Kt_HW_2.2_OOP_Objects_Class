import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

class WallServiceTest {
    @BeforeTest

    fun clearBeforeTest() {
        WallService.clear()
    }

    @Test
    fun addShouldChangeId() {
        val post = Post(id = 0, ownerId = 1, fromId = 1, text = "Hello", likes = Likes(0))
        val result = WallService.add(post)
        assertEquals(1, result.id)
    }

    @Test
    fun updateShouldReturnTrue() {
        val post = Post(id = 0, ownerId = 1, fromId = 1, text = "Hello", likes = Likes(0))
        val added = WallService.add(post)
        val updated = added.copy(text = "Hello Kotlin", likes = Likes(2))
        val result = WallService.update(updated)
        assertEquals(true, result)
    }

    @Test
    fun updateShouldReturnFalse() {
        val post = Post(id = 0, ownerId = 1, fromId = 1, text = "Hello", likes = Likes(0))
        WallService.add(post)
        val fakeUpdated = Post(id = 99, ownerId = 1, fromId = 1, text = "Hello Kotlin", likes = Likes(0))
        val result = WallService.update(fakeUpdated)
        assertEquals(false, result)
    }
}