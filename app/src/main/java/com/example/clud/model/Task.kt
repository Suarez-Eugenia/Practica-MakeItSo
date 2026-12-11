package com.example.clud.model

data class Task(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val url: String = "",
    val date: String = "Tue, 18 Oct 2022",
    val time: String = "12:00 PM",
    val priority: String = "High",
    val flag: String = "Off",
    val isCompleted: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
) {
    fun toMap(): Map<String, Any> {
        return mapOf(
            "id" to id,
            "title" to title,
            "description" to description,
            "url" to url,
            "date" to date,
            "time" to time,
            "priority" to priority,
            "flag" to flag,
            "isCompleted" to isCompleted,
            "timestamp" to timestamp
        )
    }

    companion object {
        fun fromMap(map: Map<String, Any>, docId: String): Task {
            return Task(
                id = docId,
                title = map["title"] as? String ?: "",
                description = map["description"] as? String ?: "",
                url = map["url"] as? String ?: "",
                date = map["date"] as? String ?: "Tue, 18 Oct 2022",
                time = map["time"] as? String ?: "12:00 PM",
                priority = map["priority"] as? String ?: "High",
                flag = map["flag"] as? String ?: "Off",
                isCompleted = map["isCompleted"] as? Boolean ?: false,
                timestamp = (map["timestamp"] as? Number)?.toLong() ?: System.currentTimeMillis()
            )
        }
    }
}
