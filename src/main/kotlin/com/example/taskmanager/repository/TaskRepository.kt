package com.example.taskmanager.repository

import com.example.taskmanager.model.TaskEntity
import com.example.taskmanager.model.TaskStatus
import com.example.taskmanager.model.TaskPriority
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
interface TaskRepository : JpaRepository<TaskEntity, Long> {

}
