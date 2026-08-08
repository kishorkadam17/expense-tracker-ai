package com.kishor.expensetracker.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.kishor.expensetracker.dto.CategorySummaryDTO;
import com.kishor.expensetracker.entity.Expense;
import com.kishor.expensetracker.entity.User;
import com.kishor.expensetracker.exception.ResourceNotFoundException;
import com.kishor.expensetracker.repository.ExpenseRepository;
import com.kishor.expensetracker.service.ExpenseService;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    // ==========================
    // Existing CRUD
    // ==========================

    @Override
    public Expense saveExpense(Expense expense) {
        return expenseRepository.save(expense);
    }

    @Override
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    @Override
    public Expense getExpenseById(Long id) {

        return expenseRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Expense not found with id: " + id));
    }

    @Override
    public Expense updateExpense(Long id, Expense expense) {

        Expense existingExpense = expenseRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Expense not found with id: " + id));

        existingExpense.setTitle(expense.getTitle());
        existingExpense.setAmount(expense.getAmount());
        existingExpense.setCategory(expense.getCategory());
        existingExpense.setDate(expense.getDate());
        existingExpense.setDescription(expense.getDescription());

        return expenseRepository.save(existingExpense);
    }

    @Override
    public void deleteExpense(Long id) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Expense not found with id: " + id));

        expenseRepository.delete(expense);
    }

    // ==========================
    // Existing Search
    // ==========================

    @Override
    public List<Expense> getExpensesByCategory(String category) {
        return expenseRepository.findByCategory(category);
    }

    @Override
    public List<Expense> getExpensesByDate(LocalDate date) {
        return expenseRepository.findByDate(date);
    }

    @Override
    public Page<Expense> getExpenses(Pageable pageable) {
        return expenseRepository.findAll(pageable);
    }

    @Override
    public Double getTotalExpenseAmount() {
        return expenseRepository.getTotalExpenseAmount();
    }

    @Override
    public List<CategorySummaryDTO> getCategorySummary() {
        return expenseRepository.getCategorySummary();
    }

    // ==========================
    // Multi User Methods
    // ==========================

    @Override
    public Expense saveExpense(User user, Expense expense) {

        expense.setUser(user);

        return expenseRepository.save(expense);
    }

    @Override
    public List<Expense> getExpensesByUser(User user) {
        return expenseRepository.findByUser(user);
    }

    @Override
    public List<Expense> getExpensesByUserAndCategory(User user, String category) {
        return expenseRepository.findByUserAndCategory(user, category);
    }

    @Override
    public List<Expense> getExpensesByUserAndDate(User user, LocalDate date) {
        return expenseRepository.findByUserAndDate(user, date);
    }

    @Override
    public Double getTotalExpenseAmount(User user) {
        return expenseRepository.getTotalExpenseAmount(user);
    }

    @Override
    public List<CategorySummaryDTO> getCategorySummary(User user) {
        return expenseRepository.getCategorySummary(user);
    }
    
 // ==========================
 // Owner Authorization
 // ==========================

 @Override
 public Expense getExpenseById(User user, Long id) {

     return expenseRepository.findByIdAndUser(id, user)
             .orElseThrow(() ->
                     new ResourceNotFoundException("Expense not found"));
 }

 @Override
 public Expense updateExpense(User user, Long id, Expense expense) {

     Expense existingExpense = expenseRepository.findByIdAndUser(id, user)
             .orElseThrow(() ->
                     new ResourceNotFoundException("Expense not found"));

     existingExpense.setTitle(expense.getTitle());
     existingExpense.setAmount(expense.getAmount());
     existingExpense.setCategory(expense.getCategory());
     existingExpense.setDate(expense.getDate());
     existingExpense.setDescription(expense.getDescription());

     return expenseRepository.save(existingExpense);
 }

 @Override
 public void deleteExpense(User user, Long id) {

     Expense expense = expenseRepository.findByIdAndUser(id, user)
             .orElseThrow(() ->
                     new ResourceNotFoundException("Expense not found"));

     expenseRepository.delete(expense);
 }
}