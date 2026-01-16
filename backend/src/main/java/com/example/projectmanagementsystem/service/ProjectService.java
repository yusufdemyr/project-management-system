package com.example.projectmanagementsystem.service;

import com.example.projectmanagementsystem.dto.ProjectCreateDTO;
import com.example.projectmanagementsystem.dto.ProjectResponseDTO;
import com.example.projectmanagementsystem.entity.Project;
import com.example.projectmanagementsystem.entity.User;
import com.example.projectmanagementsystem.exception.ResourceNotFoundException;
import com.example.projectmanagementsystem.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectResponseDTO createProject(ProjectCreateDTO request, User currentUser) {
        Project project = Project.builder()
                .name(request.getName())
                .description(request.getDescription())
                .owner(currentUser)
                .build();
        Project saved = projectRepository.save(project);
        return mapToDTO(saved);
    }

    public List<ProjectResponseDTO> getMyProjects(User currentUser) {
        List<Project> projects = projectRepository.findByOwnerId(currentUser.getId());
        return projects.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public ProjectResponseDTO getProjectById(Long id, User currentUser) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
        
        // Simple authorization check
        // In real app maybe allow if user is a member, passing admin check for now if role based
        if (!project.getOwner().getId().equals(currentUser.getId())) {
             // throw new AccessDeniedException("You do not have access to this project");
             // For simplicity, let's assume if you know the ID you can view it? 
             // NO, strict guidelines: check ownership or logic.
             throw new AccessDeniedException("Not authorized to view this project");
        }
        return mapToDTO(project);
    }
    
    public void deleteProject(Long id, User currentUser) {
         Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
         
         if (!project.getOwner().getId().equals(currentUser.getId())) {
             throw new AccessDeniedException("Not authorized to delete this project");
         }
         projectRepository.delete(project);
    }

    private ProjectResponseDTO mapToDTO(Project project) {
        return ProjectResponseDTO.builder()
                .id(project.getId())
                .name(project.getName())
                .description(project.getDescription())
                .ownerId(project.getOwner().getId())
                .ownerName(project.getOwner().getName())
                .createdAt(project.getCreatedAt())
                .build();
    }
}
