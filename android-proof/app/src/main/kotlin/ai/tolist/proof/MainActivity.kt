package ai.tolist.proof

import android.app.Activity
import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var resultView: TextView
    private lateinit var store: SharedPreferencesTaskStore
    private lateinit var operation: CreateTaskOperation

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        store = SharedPreferencesTaskStore(getSharedPreferences(PREFERENCES, MODE_PRIVATE))
        operation = CreateTaskOperation(store)
        setContentView(buildContent())
        handleIntent(intent)
    }

    override fun onNewIntent(intent: android.content.Intent?) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleIntent(intent)
    }

    private fun buildContent(): LinearLayout {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 64, 48, 48)
        }
        root.addView(TextView(this).apply {
            text = "Task assistant proof"
            textSize = 24f
        })
        root.addView(TextView(this).apply {
            text = "App Actions probe: the external assistant should deliver a typed CREATE_TASK intent."
            textSize = 16f
            setPadding(0, 24, 0, 24)
        })
        resultView = TextView(this).apply {
            text = "Waiting for an assistant invocation."
            textSize = 18f
            gravity = Gravity.START
        }
        root.addView(resultView)
        return root
    }

    private fun handleIntent(intent: android.content.Intent?) {
        if (intent?.action != CREATE_TASK_ACTION) return
        val result = operation.invoke(intent.getStringExtra(TASK_TITLE_EXTRA))
        Log.i(LOG_TAG, "HITL_ASSISTANT requestId=${result.requestId} result=$result")
        resultView.text = when (result) {
            is TaskActionResult.Success -> "SUCCESS\n\n${result.spokenSummary}\n\nTask id: ${result.task.id}"
            is TaskActionResult.Failure -> "FAILURE\n\n${result.code}: ${result.message}"
        }
    }

    private companion object {
        const val PREFERENCES = "proof_state"
        const val LOG_TAG = "HITL_ASSISTANT"
        const val CREATE_TASK_ACTION = "ai.tolist.proof.CREATE_TASK"
        const val TASK_TITLE_EXTRA = "taskTitle"
    }
}
