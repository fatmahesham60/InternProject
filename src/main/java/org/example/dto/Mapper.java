package org.example.dto;
import org.example.entities.Task;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

//todo: this need to be updated later
@Component
public class Mapper {

            // Task Entity -> TaskDTO
            public TaskDto toDto(Task task) {
            TaskDto taskDto = new TaskDto();
            taskDto.setId(task.getId());
            taskDto.setTitle(task.getTitle());
            taskDto.setDescription(task.getDescription());
            taskDto.setStatus(task.getStatus());
            taskDto.setDueDate(task.getDueDate());
            return taskDto;
        }

//         task DTO => task Entity

        public Task toEntity(TaskDto taskDto) {
            Task task = new Task();
            task.setTitle(taskDto.getTitle());
            task.setDescription(taskDto.getDescription());
            task.setStatus(taskDto.getStatus());
            task.setDueDate(taskDto.getDueDate());
            return task;
        }


            // List<Task> => List<TaskDto>
            public List<TaskDto> toDtoList(List<Task> tasks) {
                return tasks.stream()
                        .map(this::toDto)
                        .collect(Collectors.toList());
            }

            // List<TaskDto> => List<Task>
            public List<Task> toEntityList(List<TaskDto> taskDtos) {
                return taskDtos.stream()
                        .map(this::toEntity)
                        .collect(Collectors.toList());
            }
        }

