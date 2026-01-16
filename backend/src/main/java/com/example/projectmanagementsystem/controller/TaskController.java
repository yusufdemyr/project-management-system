package com.example.projectmanagementsystem.controller;

import com.example.projectmanagementsystem.dto.TaskCreateDTO;
import com.example.projectmanagementsystem.dto.TaskResponseDTO;
import com.example.projectmanagementsystem.dto.TaskUpdateStatusDTO;
import com.example.projectmanagementsystem.entity.User;
import com.example.projectmanagementsystem.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskResponseDTO> createTask(
            @RequestBody @Valid TaskCreateDTO request,
            @AuthenticationPrincipal User currentUser
    ) {
        return ResponseEntity.ok(taskService.createTask(request, currentUser));
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> getTasks(
            @RequestParam Long projectId,
            @AuthenticationPrincipal User currentUser
    ) {
        return ResponseEntity.ok(taskService.getTasksByProject(projectId, currentUser));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<TaskResponseDTO> updateTaskStatus(
            @PathVariable Long id,
            @RequestBody @Valid TaskUpdateStatusDTO request,
            @AuthenticationPrincipal User currentUser
    ) {
        return ResponseEntity.ok(taskService.updateTaskStatus(id, request, currentUser));
    }
}
