package com.kishor.expensetracker.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.kishor.expensetracker.dto.CategorySummaryDTO;
import com.kishor.expensetracker.entity.Expense;
import com.kishor.expensetracker.entity.User;

public interface ExpenseService {

    // CRUD
    Expense saveExpense(Expense expense);

    List<Expense> getAllExpenses();

    Expense getExpenseById(Long id);

    Expense updateExpense(Long id, Expense expense);

    void deleteExpense(Long id);

    // Search
    List<Expense> getExpensesByCategory(String category);

    List<Expense> getExpensesByDate(LocalDate date);

    // Pagination
    Page<Expense> getExpenses(Pageable pageable);

    // Reports
    Double getTotalExpenseAmount();

    List<CategorySummaryDTO> getCategorySummary();

    // ==========================
    // Multi-User Methods
    // ==========================

    Expense saveExpense(User user, Expense expense);

    List<Expense> getExpensesByUser(User user);

    List<Expense> getExpensesByUserAndCategory(User user, String category);

    List<Expense> getExpensesByUserAndDate(User user, LocalDate date);

    Double getTotalExpenseAmount(User user);

    List<CategorySummaryDTO> getCategorySummary(User user);
    Expense getExpenseById(User user, Long id);

    Expense updateExpense(User user, Long id, Expense expense);

    void deleteExpense(User user, Long id);
}