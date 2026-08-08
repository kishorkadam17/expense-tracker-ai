package com.kishor.expensetracker.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.kishor.expensetracker.dto.BudgetStatusResponse;

import com.kishor.expensetracker.entity.Budget;
import com.kishor.expensetracker.entity.User;
import com.kishor.expensetracker.service.BudgetService;
import com.kishor.expensetracker.service.UserService;

@RestController
@RequestMapping("/api/budget")
@CrossOrigin("*")
public class BudgetController {

    private final BudgetService budgetService;
    private final UserService userService;

    public BudgetController(
            BudgetService budgetService,
            UserService userService) {

        this.budgetService = budgetService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<Budget> saveBudget(
            @RequestBody Budget budget,
            Authentication authentication) {

        User user = userService.findByEmail(authentication.getName());

        return ResponseEntity.ok(
                budgetService.saveBudget(user, budget));
    }

    @GetMapping("/current")
    public ResponseEntity<Budget> getCurrentBudget(
            Authentication authentication) {

        User user = userService.findByEmail(authentication.getName());

        return ResponseEntity.ok(
                budgetService.getCurrentBudget(user));
    }
 // ==========================
 // Budget Status
 // ==========================
 @GetMapping("/status")
 public ResponseEntity<BudgetStatusResponse> getBudgetStatus(
         Authentication authentication) {

     User user = userService.findByEmail(authentication.getName());

     return ResponseEntity.ok(
             budgetService.getBudgetStatus(user));
 }
}