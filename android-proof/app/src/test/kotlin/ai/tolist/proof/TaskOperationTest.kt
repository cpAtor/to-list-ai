package ai.tolist.proof

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TaskOperationTest {
    @Test
    fun `valid title creates a task and returns a truthful success`() {
        val operation = CreateTaskOperation(InMemoryTaskStore()) { "request-1" }

        val result = operation.invoke("  Buy milk  ")

        assertTrue(result is TaskActionResult.Success)
        result as TaskActionResult.Success
        assertEquals("request-1", result.requestId)
        assertEquals("Buy milk", result.task.title)
        assertEquals("Created task: Buy milk", result.spokenSummary)
    }

    @Test
    fun `missing title fails without creating a task`() {
        val store = InMemoryTaskStore()
        val operation = CreateTaskOperation(store) { "request-2" }

        val result = operation.invoke("  ")

        assertEquals(
            TaskActionResult.Failure(
                requestId = "request-2",
                code = "missing_task_title",
                message = "No task title was supplied; nothing was changed.",
            ),
            result,
        )
        assertEquals(null, store.latest())
    }
}
