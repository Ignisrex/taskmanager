package com.example.taskmanager.service

import jakarta.transaction.Transactional
import org.springframework.stereotype.Service
import com.example.taskmanager.model.TaskEntity
import com.example.taskmanager.repository.TaskRepository
import com.example.taskmanager.model.TaskDto
import com.example.taskmanager.model.toDto
import com.example.taskmanager.model.toEntity
import com.example.taskmanager.model.updateFromDto 
import com.example.taskmanager.exception.*
import java.time.LocalDateTime  

@Service
class TaskService(private val taskRepository: TaskRepository) {

    fun getTaskById(id: Long): TaskDto {
    return taskRepository.findById(id)
        .map { it.toDto() }
        .orElseThrow { TaskNotFoundException(id) }
    }

    fun getAllTasks(): List<TaskDto> {
        return taskRepository.findAll().map { it.toDto() }
    }

    @Transactional
    fun addTask(task: TaskDto): TaskDto {

        validateTaskData(task)
    
        return taskRepository.save(task.toEntity()).toDto()
    }

    @Transactional
    fun deleteTask(id: Long) {
        if (!taskRepository.existsById(id)) {
            throw TaskNotFoundException(id)
        }
        taskRepository.deleteById(id)
    }

    @Transactional
    fun updateTask(id: Long, task: TaskDto): TaskDto {
        val existingTask = taskRepository.findById(id).orElseThrow { TaskNotFoundException(id) }

       validateTaskData(task)

        return taskRepository.save(existingTask.updateFromDto(task)).toDto()
    }

    private fun validateTaskData(task: TaskDto) {
        if (task.title.isBlank()) {
            throw InvalidTaskDataException("Title is required")
        }

        if (task.title.length > 255) {
            throw InvalidTaskDataException("Title must not exceed 255 characters")
        }  

        if (task.dueDate?.isBefore(LocalDateTime.now()) == true) {
            throw InvalidTaskDataException("Due date must be in the future")
        }
    }
}
