import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

// Hands-on 3: Test Lifecycle & Setup (@BeforeEach)
// Tugas: Gunakan @BeforeEach untuk menyiapkan fixture sebelum setiap test,
// lalu verifikasi behavior TodoList (add, remove, size, isEmpty).

class TodoListTest {git g

    private lateinit var todoList: TodoList

    @BeforeEach
    fun setUp() {
        todoList = TodoList()
    }

    @Test
    @DisplayName("TodoList yang baru dibuat harus kosong")
    fun testInitialState() {
        assertTrue(todoList.isEmpty())
        assertEquals(0, todoList.size())
    }

    @Test
    @DisplayName("Menambah item ke TodoList")
    fun testAdd() {
        todoList.add("Belajar Testing")
        assertFalse(todoList.isEmpty())
        assertEquals(1, todoList.size())
    }

    @Test
    @DisplayName("Menghapus item dari TodoList")
    fun testRemove() {
        todoList.add("Belajar Testing")
        val isRemoved = todoList.remove("Belajar Testing")
        assertTrue(isRemoved)
        assertTrue(todoList.isEmpty())
        assertEquals(0, todoList.size())
    }
}
