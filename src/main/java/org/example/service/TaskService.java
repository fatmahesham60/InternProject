package org.example.service;

import org.example.dto.TaskDto;
import org.example.entities.TaskStatus;

import java.util.List;

public interface TaskService {

    TaskDto createTask(TaskDto taskDto);
    List<TaskDto> getTasks();
    List<TaskDto> getTasksByStatus(TaskStatus status);
    List<TaskDto> getTasksByTitle(String title);
    TaskDto updateTask(TaskDto taskDto);
    void deleteTask(Long taskId);
}
