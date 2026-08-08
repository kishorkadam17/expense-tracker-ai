package com.kishor.expensetracker.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.kishor.expensetracker.dto.CategorySummaryDTO;
import com.kishor.expensetracker.entity.Expense;
import com.kishor.expensetracker.entity.User;
import com.kishor.expensetracker.service.ExpenseService;
import com.kishor.expensetracker.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin("*")
public class ExpenseController {

    private final ExpenseService expenseService;
    private final UserService userService;

    public ExpenseController(
            ExpenseService expenseService,
            UserService userService) {

        this.expenseService = expenseService;
        this.userService = userService;
    }

    // ==========================
    // Add Expense
    // ==========================
    @PostMapping
    public ResponseEntity<Expense> addExpense(
            @Valid @RequestBody Expense expense,
            Authentication authentication) {

        User user = userService.findByEmail(authentication.getName());

        Expense savedExpense = expenseService.saveExpense(user, expense);

        return new ResponseEntity<>(savedExpense, HttpStatus.CREATED);
    }

    // ==========================
    // Get Logged-in User Expenses
    // ==========================
    @GetMapping
    public ResponseEntity<List<Expense>> getAllExpenses(
            Authentication authentication) {

        User user = userService.findByEmail(authentication.getName());

        return ResponseEntity.ok(expenseService.getExpensesByUser(user));
    }

    // ==========================
    // Get Expense By ID (Owner Only)
    // ==========================
    @GetMapping("/{id}")
    public ResponseEntity<Expense> getExpenseById(
            @PathVariable Long id,
            Authentication authentication) {

        User user = userService.findByEmail(authentication.getName());

        return ResponseEntity.ok(expenseService.getExpenseById(user, id));
    }

    // ==========================
    // Update Expense (Owner Only)
    // ==========================
    @PutMapping("/{id}")
    public ResponseEntity<Expense> updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody Expense expense,
            Authentication authentication) {

        User user = userService.findByEmail(authentication.getName());

        return ResponseEntity.ok(
                expenseService.updateExpense(user, id, expense));
    }

    // ==========================
    // Delete Expense (Owner Only)
    // ==========================
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExpense(
            @PathVariable Long id,
            Authentication authentication) {

        User user = userService.findByEmail(authentication.getName());

        expenseService.deleteExpense(user, id);

        return ResponseEntity.ok("Expense deleted successfully.");
    }

    // ==========================
    // Category
    // ==========================
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Expense>> getExpensesByCategory(
            @PathVariable String category,
            Authentication authentication) {

        User user = userService.findByEmail(authentication.getName());

        return ResponseEntity.ok(
                expenseService.getExpensesByUserAndCategory(user, category));
    }

    // ==========================
    // Date
    // ==========================
    @GetMapping("/date/{date}")
    public ResponseEntity<List<Expense>> getExpensesByDate(
            @PathVariable LocalDate date,
            Authentication authentication) {

        User user = userService.findByEmail(authentication.getName());

        return ResponseEntity.ok(
                expenseService.getExpensesByUserAndDate(user, date));
    }

    // ==========================
    // Pagination
    // ==========================
    @GetMapping("/page")
    public ResponseEntity<Page<Expense>> getExpenses(Pageable pageable) {

        return ResponseEntity.ok(expenseService.getExpenses(pageable));
    }

    // ==========================
    // Total Expense
    // ==========================
    @GetMapping("/total")
    public ResponseEntity<Double> getTotalExpense(
            Authentication authentication) {

        User user = userService.findByEmail(authentication.getName());

        return ResponseEntity.ok(
                expenseService.getTotalExpenseAmount(user));
    }

    // ==========================
    // Category Summary
    // ==========================
    @GetMapping("/category-summary")
    public ResponseEntity<List<CategorySummaryDTO>> getCategorySummary(
            Authentication authentication) {

        User user = userService.findByEmail(authentication.getName());

        return ResponseEntity.ok(
                expenseService.getCategorySummary(user));
    }
}