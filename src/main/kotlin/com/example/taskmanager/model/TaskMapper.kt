package com.example.taskmanager.model

import java.time.LocalDateTime

fun TaskEntity.toDto(): TaskDto = TaskDto(
    id = this.id,
    title = this.title,
    description = this.description,
    status = this.status.name,
    priority = this.priority.name,
    dueDate = this.dueDate,
    createdAt = this.createdAt,
    updatedAt = this.updatedAt
)

fun TaskDto.toEntity(): TaskEntity = TaskEntity(
    id = this.id ?: 0,
    title = this.title,
    description = this.description,
    status = this.status?.let { TaskStatus.valueOf(it.uppercase()) } ?: TaskStatus.PENDING,
    priority = this.priority?.let { TaskPriority.valueOf(it.uppercase()) } ?: TaskPriority.MEDIUM,
    dueDate = this.dueDate,
    createdAt = this.createdAt ?: LocalDateTime.now(),
    updatedAt = this.updatedAt ?: LocalDateTime.now()
)

fun TaskEntity.updateFromDto(dto: TaskDto): TaskEntity = this.copy(
    title = dto.title,
    description = dto.description,
    status = dto.status?.let { TaskStatus.valueOf(it.uppercase()) } ?: this.status,
    priority = dto.priority?.let { TaskPriority.valueOf(it.uppercase()) } ?: this.priority,
    dueDate = dto.dueDate,
    updatedAt = LocalDateTime.now()
)

   