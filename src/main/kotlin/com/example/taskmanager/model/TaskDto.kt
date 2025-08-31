package com.example.taskmanager.model

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import java.time.LocalDateTime

data class TaskDto(
    @JsonIgnore
    val id: Long? = null,
    
    @field:NotBlank(message = "Title is required")
    @field:Size(max = 255, message = "Title must not exceed 255 characters")
    val title: String,
    
    @field:Size(max = 1000, message = "Description must not exceed 1000 characters")
    val description: String? = null,
    
    val status: String? = null,
    val priority: String? = "MEDIUM",
    val dueDate: LocalDateTime? = null,
    
    @JsonIgnore
    val createdAt: LocalDateTime? = null,
    
    @JsonIgnore
    val updatedAt: LocalDateTime? = null
)
