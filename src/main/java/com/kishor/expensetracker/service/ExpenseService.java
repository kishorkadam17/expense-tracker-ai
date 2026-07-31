package com.kishor.expensetracker.service;

import java.util.List;

import com.kishor.expensetracker.entity.Expense;

public interface ExpenseService {

    // Create Expense
    Expense saveExpense(Expense expense);

    // Get All Expenses
    List<Expense> getAllExpenses();

    // Get Expense By ID
    Expense getExpenseById(Long id);

    // Update Expense
    Expense updateExpense(Long id, Expense expense);

    // Delete Expense
    void deleteExpense(Long id);
}