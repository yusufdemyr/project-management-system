package com.example.projectmanagementsystem.controller;

import com.example.projectmanagementsystem.dto.AuthResponse;
import com.example.projectmanagementsystem.dto.ForgotPasswordRequest;
import com.example.projectmanagementsystem.dto.LoginRequest;
import com.example.projectmanagementsystem.dto.RegisterRequest;
import com.example.projectmanagementsystem.dto.ResetPasswordRequest;
import com.example.projectmanagementsystem.service.AuthService;
import com.example.projectmanagementsystem.service.PasswordResetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final PasswordResetService passwordResetService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @RequestBody @Valid RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody @Valid LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<Map<String, String>> forgotPassword(
            @RequestBody @Valid ForgotPasswordRequest request) {
        // In production, don't return the token - send it via email instead
        String token = passwordResetService.createPasswordResetToken(request);

        // For development, return the token (remove in production)
        return ResponseEntity.ok(Map.of(
                "message", "Password reset link has been sent to your email",
                "token", token // Remove this in production!
        ));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<Map<String, String>> resetPassword(
            @RequestBody @Valid ResetPasswordRequest request) {
        passwordResetService.resetPassword(request);
        return ResponseEntity.ok(Map.of("message", "Password has been reset successfully"));
    }

    @GetMapping("/validate-reset-token")
    public ResponseEntity<Map<String, Boolean>> validateResetToken(
            @RequestParam String token) {
        boolean isValid = passwordResetService.validateToken(token);
        return ResponseEntity.ok(Map.of("valid", isValid));
    }
}
