package com.example.projectmanagementsystem.service;

import com.example.projectmanagementsystem.dto.ForgotPasswordRequest;
import com.example.projectmanagementsystem.dto.ResetPasswordRequest;
import com.example.projectmanagementsystem.entity.PasswordResetToken;
import com.example.projectmanagementsystem.entity.User;
import com.example.projectmanagementsystem.exception.BadRequestException;
import com.example.projectmanagementsystem.exception.ResourceNotFoundException;
import com.example.projectmanagementsystem.repository.PasswordResetTokenRepository;
import com.example.projectmanagementsystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PasswordResetService {

    private final UserRepository userRepository;
    private final PasswordResetTokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;

    private static final int TOKEN_EXPIRY_HOURS = 24;

    @Transactional
    public String createPasswordResetToken(ForgotPasswordRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + request.getEmail()));

        // Delete any existing tokens for this user
        tokenRepository.deleteByUserId(user.getId());

        // Generate new token
        String token = UUID.randomUUID().toString();

        PasswordResetToken resetToken = PasswordResetToken.builder()
                .token(token)
                .user(user)
                .expiryDate(LocalDateTime.now().plusHours(TOKEN_EXPIRY_HOURS))
                .used(false)
                .build();

        tokenRepository.save(resetToken);

        // In a real application, you would send an email here with the reset link
        // For now, we'll log the token (for development/testing purposes)
        log.info("Password reset token generated for user {}: {}", user.getEmail(), token);
        log.info("Reset link: http://localhost:3000/auth/reset-password?token={}", token);

        return token;
    }

    @Transactional
    public void resetPassword(ResetPasswordRequest request) {
        PasswordResetToken resetToken = tokenRepository.findByToken(request.getToken())
                .orElseThrow(() -> new BadRequestException("Invalid or expired reset token"));

        if (resetToken.isUsed()) {
            throw new BadRequestException("This reset token has already been used");
        }

        if (resetToken.isExpired()) {
            throw new BadRequestException("This reset token has expired");
        }

        User user = resetToken.getUser();
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        // Mark token as used
        resetToken.setUsed(true);
        tokenRepository.save(resetToken);

        log.info("Password reset successfully for user: {}", user.getEmail());
    }

    public boolean validateToken(String token) {
        return tokenRepository.findByToken(token)
                .map(t -> !t.isUsed() && !t.isExpired())
                .orElse(false);
    }
}
