package com.example.projectmanagementsystem.controller;

import com.example.projectmanagementsystem.dto.ProjectCreateDTO;
import com.example.projectmanagementsystem.dto.ProjectResponseDTO;
import com.example.projectmanagementsystem.entity.User;
import com.example.projectmanagementsystem.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public ResponseEntity<ProjectResponseDTO> createProject(
            @RequestBody @Valid ProjectCreateDTO request,
            @AuthenticationPrincipal User currentUser
    ) {
        return ResponseEntity.ok(projectService.createProject(request, currentUser));
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponseDTO>> getMyProjects(
            @AuthenticationPrincipal User currentUser
    ) {
        return ResponseEntity.ok(projectService.getMyProjects(currentUser));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> getProjectById(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser
    ) {
        return ResponseEntity.ok(projectService.getProjectById(id, currentUser));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(
            @PathVariable Long id,
            @AuthenticationPrincipal User currentUser
    ) {
        projectService.deleteProject(id, currentUser);
        return ResponseEntity.noContent().build();
    }
}
