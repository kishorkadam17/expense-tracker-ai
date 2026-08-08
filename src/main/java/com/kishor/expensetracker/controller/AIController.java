package com.kishor.expensetracker.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kishor.expensetracker.dto.AIInsightResponse;
import com.kishor.expensetracker.entity.User;
import com.kishor.expensetracker.service.AIInsightService;
import com.kishor.expensetracker.service.UserService;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin("*")
public class AIController {

    private final AIInsightService aiInsightService;
    private final UserService userService;

    public AIController(
            AIInsightService aiInsightService,
            UserService userService) {

        this.aiInsightService = aiInsightService;
        this.userService = userService;
    }

    @GetMapping("/insights")
    public ResponseEntity<AIInsightResponse> getInsights(
            Authentication authentication) {

        User user =
                userService.findByEmail(authentication.getName());

        return ResponseEntity.ok(
                aiInsightService.generateInsights(user));
    }
}