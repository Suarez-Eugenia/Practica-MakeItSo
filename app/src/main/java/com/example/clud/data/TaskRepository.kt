package com.example.clud.data

import com.example.clud.model.Task
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class TaskRepository {
    private val firestore: FirebaseFirestore? = try {
        FirebaseFirestore.getInstance()
    } catch (e: Exception) {
        null
    }

    private val collection = firestore?.collection("tasks")

    fun getTasks(): Flow<List<Task>> = callbackFlow {
        val col = collection
        if (col == null) {
            trySend(listOf(Task(id = "1", title = "Firebase Summit", date = "Tue, 18 Oct 2022", isCompleted = true)))
            close()
            return@callbackFlow
        }

        val subscription = col.addSnapshotListener { snapshot, error ->
            if (error != null) {
                trySend(emptyList())
                return@addSnapshotListener
            }
            if (snapshot != null) {
                val tasks = snapshot.documents.map { doc ->
                    Task.fromMap(doc.data ?: emptyMap(), doc.id)
                }
                trySend(tasks)
            }
        }
        awaitClose { subscription.remove() }
    }

    suspend fun saveTask(task: Task) {
        val col = collection
        if (col == null) return
        if (task.id.isEmpty()) {
            val docRef = col.document()
            val newTask = task.copy(id = docRef.id)
            docRef.set(newTask.toMap()).await()
        } else {
            col.document(task.id).set(task.toMap()).await()
        }
    }

    suspend fun deleteTask(taskId: String) {
        val col = collection ?: return
        if (taskId.isNotEmpty()) {
            col.document(taskId).delete().await()
        }
    }
}
