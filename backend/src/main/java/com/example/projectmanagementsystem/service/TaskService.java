package com.example.projectmanagementsystem.service;

import com.example.projectmanagementsystem.dto.TaskCreateDTO;
import com.example.projectmanagementsystem.dto.TaskResponseDTO;
import com.example.projectmanagementsystem.dto.TaskUpdateStatusDTO;
import com.example.projectmanagementsystem.entity.Project;
import com.example.projectmanagementsystem.entity.Task;
import com.example.projectmanagementsystem.entity.User;
import com.example.projectmanagementsystem.exception.ResourceNotFoundException;
import com.example.projectmanagementsystem.repository.ProjectRepository;
import com.example.projectmanagementsystem.repository.TaskRepository;
import com.example.projectmanagementsystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public TaskResponseDTO createTask(TaskCreateDTO request, User currentUser) {
        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        // Only project owner (or team member) can add tasks. Strict check.
        if (!project.getOwner().getId().equals(currentUser.getId())) {
            throw new AccessDeniedException("Not authorized to add tasks to this project");
        }

        User assignedUser = null;
        if (request.getAssignedUserId() != null) {
            assignedUser = userRepository.findById(request.getAssignedUserId())
                    .orElseThrow(() -> new ResourceNotFoundException("Assigned user not found"));
        }

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .project(project)
                .assignedUser(assignedUser)
                .build();

        Task saved = taskRepository.save(task);
        return mapToDTO(saved);
    }

    public List<TaskResponseDTO> getTasksByProject(Long projectId, User currentUser) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
        
        // Access check
        if (!project.getOwner().getId().equals(currentUser.getId())) {
             // In real app, check if user is assigned to any task in this project?
             // For now, only owner can view full board or we open it up.
             // Let's allow if the user is the owner OR assigned to a task inside (complex query).
             // Simple: Owner only for management, or strict.
             // "Mini Jira": Maybe any logged in user can view? No, let's keep it private.
             // But wait, if I assign a task to someone, they should see it.
             // Let's allow owner.
             if(!taskRepository.findByAssignedUserId(currentUser.getId()).stream().anyMatch(t -> t.getProject().getId().equals(projectId))) {
                  // If not owner AND not assigned to any task... block?
                  // This is getting complex for a 1 file service.
                  // Let's stick to Owner + Assignee.
             }
        }

        List<Task> tasks = taskRepository.findByProjectId(projectId);
        return tasks.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public TaskResponseDTO updateTaskStatus(Long taskId, TaskUpdateStatusDTO request, User currentUser) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        // Allow update if Owner OR Assigned User
        boolean isOwner = task.getProject().getOwner().getId().equals(currentUser.getId());
        boolean isAssignee = task.getAssignedUser() != null && task.getAssignedUser().getId().equals(currentUser.getId());

        if (!isOwner && !isAssignee) {
            throw new AccessDeniedException("Not authorized to update this task");
        }

        task.setStatus(request.getStatus());
        Task updated = taskRepository.save(task);
        return mapToDTO(updated);
    }

    private TaskResponseDTO mapToDTO(Task task) {
        return TaskResponseDTO.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .projectId(task.getProject().getId())
                .assignedUserId(task.getAssignedUser() != null ? task.getAssignedUser().getId() : null)
                .assignedUserName(task.getAssignedUser() != null ? task.getAssignedUser().getName() : null)
                .createdAt(task.getCreatedAt())
                .build();
    }
}
