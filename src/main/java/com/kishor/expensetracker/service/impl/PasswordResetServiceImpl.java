package com.kishor.expensetracker.service.impl;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.kishor.expensetracker.entity.PasswordResetToken;
import com.kishor.expensetracker.entity.User;
import com.kishor.expensetracker.repository.PasswordResetTokenRepository;
import com.kishor.expensetracker.repository.UserRepository;
import com.kishor.expensetracker.service.EmailService;
import com.kishor.expensetracker.service.PasswordResetService;

@Service
public class PasswordResetServiceImpl
        implements PasswordResetService {

    private final PasswordResetTokenRepository tokenRepository;
    private final UserRepository userRepository;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;

    public PasswordResetServiceImpl(
            PasswordResetTokenRepository tokenRepository,
            UserRepository userRepository,
            EmailService emailService,
            PasswordEncoder passwordEncoder) {

        this.tokenRepository = tokenRepository;
        this.userRepository = userRepository;
        this.emailService = emailService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void sendOtp(String email) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "No account found with this email"
                        ));

        String otp =
                String.format(
                        "%06d",
                        new Random().nextInt(1000000)
                );

        PasswordResetToken token =
                new PasswordResetToken();

        token.setEmail(user.getEmail());
        token.setOtp(otp);
        token.setExpiryTime(
                LocalDateTime.now().plusMinutes(10)
        );
        token.setVerified(false);

        tokenRepository.save(token);

        emailService.sendOtp(
                user.getEmail(),
                otp
        );
    }

    @Override
    public void verifyOtp(
            String email,
            String otp) {

        PasswordResetToken token =
                tokenRepository
                        .findTopByEmailOrderByIdDesc(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "OTP not found"
                                ));

        if (LocalDateTime.now()
                .isAfter(token.getExpiryTime())) {

            throw new RuntimeException(
                    "OTP has expired"
            );
        }

        if (!token.getOtp().equals(otp)) {

            throw new RuntimeException(
                    "Invalid OTP"
            );
        }

        token.setVerified(true);

        tokenRepository.save(token);
    }

    @Override
    public void resetPassword(
            String email,
            String newPassword) {

        PasswordResetToken token =
                tokenRepository
                        .findTopByEmailOrderByIdDesc(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "OTP verification required"
                                ));

        if (!token.isVerified()) {

            throw new RuntimeException(
                    "Please verify OTP first"
            );
        }

        if (LocalDateTime.now()
                .isAfter(token.getExpiryTime())) {

            throw new RuntimeException(
                    "OTP has expired"
            );
        }

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"
                                ));

        user.setPassword(
                passwordEncoder.encode(
                        newPassword
                )
        );

        userRepository.save(user);

        tokenRepository.delete(token);
    }
}