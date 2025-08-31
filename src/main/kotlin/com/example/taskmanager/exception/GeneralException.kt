package com.example.taskmanager.exception
class GeneralException(message: String) : RuntimeException(message)
class TaskNotFoundException(id: Long) : RuntimeException("Task with id $id not found")
class InvalidTaskDataException(message: String) : RuntimeException(message)