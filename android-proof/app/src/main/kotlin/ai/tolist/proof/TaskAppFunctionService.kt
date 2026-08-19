package ai.tolist.proof

import androidx.annotation.RequiresApi
import androidx.appfunctions.AppFunction
import androidx.appfunctions.AppFunctionInvalidArgumentException
import androidx.appfunctions.AppFunctionSerializable
import androidx.appfunctions.AppFunctionService
import androidx.appfunctions.AppFunctionServiceEntryPoint

/** The typed input accepted by the Task AppFunction. */
@AppFunctionSerializable(isDescribedByKDoc = true)
data class CreateTaskParams(
    /** The title of the Task to create. */
    val title: String,
)

/** The structured result returned after creating a Task. */
@AppFunctionSerializable(isDescribedByKDoc = true)
data class CreateTaskResponse(
    /** The stable identifier assigned to the created Task. */
    val taskId: String,
    /** The exact title saved by the app. */
    val title: String,
    /** A concise result suitable for assistant text or speech. */
    val spokenSummary: String,
)

/**
 * Exposes the smallest app-owned Task mutation to Android system agents.
 *
 * This service deliberately calls the same operation used by the manual probe
 * Activity. It does not call Gemini, invent a success result, or mutate Google
 * Tasks.
 */
@RequiresApi(36)
@AppFunctionServiceEntryPoint(
    serviceName = "TaskAppFunctionService",
    appFunctionXmlFileName = "task_app_function_service",
)
abstract class BaseTaskAppFunctionService : AppFunctionService() {
    private val store: SharedPreferencesTaskStore by lazy {
        SharedPreferencesTaskStore(
            applicationContext.getSharedPreferences("proof_state", MODE_PRIVATE),
        )
    }

    /**
     * Creates one Task in the app's local Task store.
     *
     * @param createTaskParams The title to save as a new Task.
     * @return The saved Task identity, title, and truthful result summary.
     */
    @AppFunction(isDescribedByKDoc = true)
    suspend fun createTask(createTaskParams: CreateTaskParams): CreateTaskResponse {
        return when (val result = CreateTaskOperation(store).invoke(createTaskParams.title)) {
            is TaskActionResult.Success -> CreateTaskResponse(
                taskId = result.task.id,
                title = result.task.title,
                spokenSummary = result.spokenSummary,
            )
            is TaskActionResult.Failure -> throw AppFunctionInvalidArgumentException(result.message)
        }
    }
}
