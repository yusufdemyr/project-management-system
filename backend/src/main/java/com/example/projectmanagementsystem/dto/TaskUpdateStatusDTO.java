package com.example.projectmanagementsystem.dto;

import com.example.projectmanagementsystem.entity.TaskStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskUpdateStatusDTO {
    @NotNull(message = "Status is required")
    private TaskStatus status;
}
