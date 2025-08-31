package com.example.taskmanager.model

import jakarta.persistence.*
import java.time.LocalDateTime


@Entity
@Table(name = "tasks")
data class TaskEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    
    @Column(nullable = false)
    val title: String,
    
    @Column(length = 1000)
    val description: String? = null,
    
    @Enumerated(EnumType.STRING)
    val status: TaskStatus = TaskStatus.PENDING,
    
    @Enumerated(EnumType.STRING)
    val priority: TaskPriority = TaskPriority.MEDIUM,
    
    @Column(name = "due_date")
    val dueDate: LocalDateTime? = null,
    
    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime = LocalDateTime.now(),
    
    @Column(name = "updated_at", nullable = false)
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

enum class TaskStatus {
    PENDING, COMPLETED
}

enum class TaskPriority {
    LOW, MEDIUM, HIGH, URGENT
}