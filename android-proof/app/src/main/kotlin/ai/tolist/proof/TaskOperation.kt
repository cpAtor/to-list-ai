package ai.tolist.proof

import java.util.UUID

data class ProofTask(val id: String, val title: String)

interface TaskStore {
    fun create(title: String): ProofTask
    fun latest(): ProofTask?
}

class InMemoryTaskStore : TaskStore {
    private var task: ProofTask? = null

    override fun create(title: String): ProofTask {
        return ProofTask(UUID.randomUUID().toString(), title).also { task = it }
    }

    override fun latest(): ProofTask? = task
}

class SharedPreferencesTaskStore(
    private val preferences: android.content.SharedPreferences,
) : TaskStore {
    override fun create(title: String): ProofTask {
        val task = ProofTask(UUID.randomUUID().toString(), title)
        preferences.edit()
            .putString(KEY_ID, task.id)
            .putString(KEY_TITLE, task.title)
            .apply()
        return task
    }

    override fun latest(): ProofTask? {
        val id = preferences.getString(KEY_ID, null) ?: return null
        val title = preferences.getString(KEY_TITLE, null) ?: return null
        return ProofTask(id, title)
    }

    private companion object {
        const val KEY_ID = "latest_task_id"
        const val KEY_TITLE = "latest_task_title"
    }
}

sealed interface TaskActionResult {
    val requestId: String

    data class Success(
        override val requestId: String,
        val task: ProofTask,
        val spokenSummary: String,
    ) : TaskActionResult

    data class Failure(
        override val requestId: String,
        val code: String,
        val message: String,
    ) : TaskActionResult
}

class CreateTaskOperation(
    private val store: TaskStore,
    private val requestId: () -> String = { UUID.randomUUID().toString() },
) {
    fun invoke(rawTitle: String?): TaskActionResult {
        val id = requestId()
        val title = rawTitle?.trim().orEmpty()
        if (title.isEmpty()) {
            return TaskActionResult.Failure(
                requestId = id,
                code = "missing_task_title",
                message = "No task title was supplied; nothing was changed.",
            )
        }

        val task = store.create(title)
        return TaskActionResult.Success(
            requestId = id,
            task = task,
            spokenSummary = "Created task: ${task.title}",
        )
    }
}
