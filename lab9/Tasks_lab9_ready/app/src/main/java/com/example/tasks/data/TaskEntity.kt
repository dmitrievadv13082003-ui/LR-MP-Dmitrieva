package com.example.tasks.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String,
    val dateMillis: Long,
    val hour: Int,
    val minute: Int,
    val createdAt: Long = System.currentTimeMillis()
)
