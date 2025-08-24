package org.example.service.Impl;
import org.example.dto.Mapper;
import org.example.dto.TaskDto;
import org.example.service.TaskService;
import org.example.entities.Task;
import org.example.entities.TaskStatus;
import org.example.entities.User;
import org.example.repository.TaskRepository;
import org.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private Mapper taskMapper;

    @Autowired
    private UserRepository userRepository;



    private User getAuthenticatedUser() {
        UserDetails userDetails = (UserDetails) SecurityContextHolder
                .getContext().getAuthentication().getPrincipal();

        return userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }


    @Override
    public TaskDto createTask(TaskDto taskDto) {
        User user = getAuthenticatedUser();
        Task task = taskMapper.toEntity(taskDto);
        task.setUser(user);
        task = taskRepository.save(task);
        return taskMapper.toDto(task);
    }

    @Override
    public List<TaskDto> getTasks() {
        User user = getAuthenticatedUser();
        List<Task> tasks = taskRepository.findByUser(user);
        return taskMapper.toDtoList(tasks);
    }


    @Override
    public List<TaskDto> getTasksByStatus(TaskStatus status) {
        User user = getAuthenticatedUser();
        List<Task> tasks = taskRepository.findByUserAndStatus(user, status);
        return taskMapper.toDtoList(tasks);
    }


    @Override
    public List<TaskDto> getTasksByTitle(String title) {
        User user = getAuthenticatedUser();
        List<Task> tasks = taskRepository.findByUserAndTitle(user, title);
        return taskMapper.toDtoList(tasks);
    }

    @Override
    public TaskDto updateTask(TaskDto taskDto) {
        User user = getAuthenticatedUser();
        Task task = taskRepository.findById(taskDto.getId())
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!task.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized: cannot update another user's task");
        }

        task.setTitle(taskDto.getTitle());
        task.setDescription(taskDto.getDescription());
        task.setStatus(taskDto.getStatus());
        task.setDueDate(taskDto.getDueDate());

        Task updated = taskRepository.save(task);
        return taskMapper.toDto(updated);
    }

    @Override
    public void deleteTask(Long taskId) {
        User user = getAuthenticatedUser();
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!task.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized: cannot delete another user's task");
        }

        taskRepository.delete(task);
    }
}

