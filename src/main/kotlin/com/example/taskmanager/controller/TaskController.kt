package com.example.taskmanager.controller

import com.example.taskmanager.model.TaskEntity
import com.example.taskmanager.model.TaskDto
import org.springframework.web.bind.annotation.*
import org.springframework.http.ResponseEntity
import com.example.taskmanager.service.TaskService
import jakarta.validation.Valid

@RestController
@RequestMapping("/api/v1") 
class TaskController(private val taskService: TaskService) {

    @GetMapping("/tasks")
    fun getAllTasks(): List<TaskDto> {
        return taskService.getAllTasks()
    }

    @PostMapping("/tasks")
    fun addTask(@RequestBody task: TaskDto): TaskDto {
        return taskService.addTask(task)
    }

    @DeleteMapping("/tasks/{id}")
    fun deleteTask(@PathVariable id: Long): ResponseEntity<String> {
        taskService.deleteTask(id)
        return ResponseEntity.ok("Task has been deleted")
    }

    @PutMapping("/tasks/{id}")
    fun updateTask(@PathVariable id: Long, @RequestBody task: TaskDto): ResponseEntity<TaskDto> {
        return ResponseEntity.ok(taskService.updateTask(id, task))
    }
}