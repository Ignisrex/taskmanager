package com.example.taskmanager.controller

import com.example.taskmanager.model.TaskDto
import com.example.taskmanager.model.TaskPriority
import com.example.taskmanager.service.TaskService
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.*

@Controller
class WebController(private val taskService: TaskService) {

    @GetMapping("/")
    fun index(model: Model): String {
        model.addAttribute("tasks", taskService.getAllTasks())
        model.addAttribute("priorities", TaskPriority.values())
        return "index"
    }

    @PostMapping("/tasks")
    @ResponseBody
    fun addTask(@ModelAttribute task: TaskDto): String {
        val savedTask = taskService.addTask(task)
        return """
            <tr id="task-${savedTask.id}" class="task-row">
              <td>
                <span class="view-mode">${savedTask.title}</span>
                <input type="text" class="edit-form inline-input" value="${savedTask.title}" style="display: none;">
              </td>
              <td>
                <span class="view-mode">${savedTask.description ?: ""}</span>
                <textarea class="edit-form inline-input" style="display: none; min-height: 60px;">${savedTask.description ?: ""}</textarea>
              </td>
              <td>
                <span class="badge badge-${savedTask.status!!.lowercase()}">${savedTask.status}</span>
              </td>
              <td>
                <span class="view-mode">
                  <span class="priority priority-${savedTask.priority!!.lowercase()}">${savedTask.priority}</span>
                </span>
                <select class="edit-form inline-input" style="display: none;">
                  <option value="LOW" ${if (savedTask.priority == "LOW") "selected" else ""}>🟢 Low</option>
                  <option value="MEDIUM" ${if (savedTask.priority == "MEDIUM") "selected" else ""}>🟡 Medium</option>
                  <option value="HIGH" ${if (savedTask.priority == "HIGH") "selected" else ""}>🟠 High</option>
                  <option value="URGENT" ${if (savedTask.priority == "URGENT") "selected" else ""}>🔴 Urgent</option>
                </select>
              </td>
              <td>
                <div class="action-buttons">
                  <button class="btn btn-sm btn-warning edit-btn" onclick="editTask(${savedTask.id})">✏️ Edit</button>
                  <button class="btn btn-sm btn-success save-btn" style="display: none;" 
                          onclick="saveTask(${savedTask.id})">💾 Save</button>
                  <button class="btn btn-sm btn-secondary cancel-btn" style="display: none;" 
                          onclick="cancelEdit(${savedTask.id})">❌ Cancel</button>
                  <button class="btn btn-sm btn-danger delete-btn" 
                          hx-delete="/tasks/${savedTask.id}" hx-target="#task-${savedTask.id}" hx-swap="outerHTML"
                          hx-confirm="Are you sure you want to delete this task?">🗑️ Delete</button>
                </div>
              </td>
            </tr>
        """.trimIndent()
    }

    @PutMapping("/tasks/{id}")
    @ResponseBody
    fun updateTask(@PathVariable id: Long, @RequestParam title: String, 
                   @RequestParam description: String?, @RequestParam priority: String): String {
        val taskDto = TaskDto(
            id = id,
            title = title,
            description = description,
            priority = priority
        )
        val updatedTask = taskService.updateTask(id, taskDto)
        return """
            <tr id="task-${updatedTask.id}" class="task-row">
              <td>
                <span class="view-mode">${updatedTask.title}</span>
                <input type="text" class="edit-form inline-input" value="${updatedTask.title}" style="display: none;">
              </td>
              <td>
                <span class="view-mode">${updatedTask.description ?: ""}</span>
                <textarea class="edit-form inline-input" style="display: none; min-height: 60px;">${updatedTask.description ?: ""}</textarea>
              </td>
              <td>
                <span class="badge badge-${updatedTask.status!!.lowercase()}">${updatedTask.status}</span>
              </td>
              <td>
                <span class="view-mode">
                  <span class="priority priority-${updatedTask.priority!!.lowercase()}">${updatedTask.priority}</span>
                </span>
                <select class="edit-form inline-input" style="display: none;">
                  <option value="LOW" ${if (updatedTask.priority == "LOW") "selected" else ""}>🟢 Low</option>
                  <option value="MEDIUM" ${if (updatedTask.priority == "MEDIUM") "selected" else ""}>🟡 Medium</option>
                  <option value="HIGH" ${if (updatedTask.priority == "HIGH") "selected" else ""}>🟠 High</option>
                  <option value="URGENT" ${if (updatedTask.priority == "URGENT") "selected" else ""}>🔴 Urgent</option>
                </select>
              </td>
              <td>
                <div class="action-buttons">
                  <button class="btn btn-sm btn-warning edit-btn" onclick="editTask(${updatedTask.id})">✏️ Edit</button>
                  <button class="btn btn-sm btn-success save-btn" style="display: none;" 
                          onclick="saveTask(${updatedTask.id})">💾 Save</button>
                  <button class="btn btn-sm btn-secondary cancel-btn" style="display: none;" 
                          onclick="cancelEdit(${updatedTask.id})">❌ Cancel</button>
                  <button class="btn btn-sm btn-danger delete-btn" 
                          hx-delete="/tasks/${updatedTask.id}" hx-target="#task-${updatedTask.id}" hx-swap="outerHTML"
                          hx-confirm="Are you sure you want to delete this task?">🗑️ Delete</button>
                </div>
              </td>
            </tr>
        """.trimIndent()
    }

    @DeleteMapping("/tasks/{id}")
    @ResponseBody
    fun deleteTask(@PathVariable id: Long): String {
        taskService.deleteTask(id)
        return "" // Returns empty content to remove the row
    }
}
