package com.example.taskmanager.exception

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(ex: MethodArgumentNotValidException): ResponseEntity<Map<String, String?>> {
        val errors = ex.bindingResult.fieldErrors.associate { it.field to it.defaultMessage }
        return ResponseEntity.badRequest().body(errors)
    }

    @ExceptionHandler(TaskNotFoundException::class)
    fun handleTaskNotFound(ex: TaskNotFoundException): ResponseEntity<Map<String, String>> {
        val error = mapOf("error" to ex.message!!)
        return ResponseEntity.status(404).body(error)
    }

    @ExceptionHandler(InvalidTaskDataException::class)
    fun handleInvalidTaskData(ex: InvalidTaskDataException): ResponseEntity<Map<String, String>> {
        val error = mapOf("error" to ex.message!!)
        return ResponseEntity.badRequest().body(error)
    }

    @ExceptionHandler(Exception::class)
    fun handleGenericException(ex: Exception): ResponseEntity<Map<String, String>> {
        //todo: log the exception
        val error = mapOf("error" to (ex.message ?: "An unexpected error occurred"))
        return ResponseEntity.status(500).body(error)
    }
}