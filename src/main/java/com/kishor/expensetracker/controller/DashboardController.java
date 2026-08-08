package com.kishor.expensetracker.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kishor.expensetracker.dto.DashboardResponse;
import com.kishor.expensetracker.entity.User;
import com.kishor.expensetracker.service.DashboardService;
import com.kishor.expensetracker.service.UserService;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin("*")
public class DashboardController {

    private final DashboardService dashboardService;
    private final UserService userService;

    public DashboardController(
            DashboardService dashboardService,
            UserService userService) {

        this.dashboardService = dashboardService;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<DashboardResponse> getDashboard(
            Authentication authentication) {

        User user = userService.findByEmail(authentication.getName());

        return ResponseEntity.ok(
                dashboardService.getDashboard(user));
    }
}