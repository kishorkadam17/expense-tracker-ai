package com.kishor.expensetracker.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.kishor.expensetracker.dto.ForgotPasswordRequest;
import com.kishor.expensetracker.dto.ResetPasswordRequest;
import com.kishor.expensetracker.dto.VerifyOtpRequest;
import com.kishor.expensetracker.service.PasswordResetService;

@RestController
@RequestMapping("/api/auth/password")
@CrossOrigin("*")
public class PasswordResetController {

    private final PasswordResetService passwordResetService;

    public PasswordResetController(
            PasswordResetService passwordResetService) {

        this.passwordResetService =
                passwordResetService;
    }

    // ==========================
    // SEND OTP
    // ==========================

    @PostMapping("/forgot")
    public ResponseEntity<String> forgotPassword(
            @RequestBody ForgotPasswordRequest request) {

        passwordResetService.sendOtp(
                request.getEmail()
        );

        return ResponseEntity.ok(
                "OTP sent successfully to your email."
        );
    }

    // ==========================
    // VERIFY OTP
    // ==========================

    @PostMapping("/verify")
    public ResponseEntity<String> verifyOtp(
            @RequestBody VerifyOtpRequest request) {

        passwordResetService.verifyOtp(
                request.getEmail(),
                request.getOtp()
        );

        return ResponseEntity.ok(
                "OTP verified successfully."
        );
    }

    // ==========================
    // RESET PASSWORD
    // ==========================

    @PostMapping("/reset")
    public ResponseEntity<String> resetPassword(
            @RequestBody ResetPasswordRequest request) {

        passwordResetService.resetPassword(
                request.getEmail(),
                request.getNewPassword()
        );

        return ResponseEntity.ok(
                "Password reset successfully."
        );
    }
}