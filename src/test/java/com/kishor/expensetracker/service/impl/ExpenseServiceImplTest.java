package com.kishor.expensetracker.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.kishor.expensetracker.entity.Expense;
import com.kishor.expensetracker.repository.ExpenseRepository;

@ExtendWith(MockitoExtension.class)
public class ExpenseServiceImplTest {

    @Mock
    private ExpenseRepository expenseRepository;

    @InjectMocks
    private ExpenseServiceImpl expenseService;

    private Expense expense;

    @BeforeEach
    void setUp() {

        expense = new Expense();

        expense.setId(1L);
        expense.setTitle("Pizza");
        expense.setAmount(350.0);
        expense.setCategory("Food");
        expense.setDate(LocalDate.now());
        expense.setDescription("Dinner");
    }

    @Test
    void testSaveExpense() {

        when(expenseRepository.save(expense)).thenReturn(expense);

        Expense savedExpense = expenseService.saveExpense(expense);

        assertNotNull(savedExpense);
        assertEquals("Pizza", savedExpense.getTitle());
        assertEquals(350.0, savedExpense.getAmount());

        verify(expenseRepository).save(expense);
    }

    @Test
    void testGetExpenseById() {

        when(expenseRepository.findById(1L))
                .thenReturn(Optional.of(expense));

        Expense foundExpense = expenseService.getExpenseById(1L);

        assertNotNull(foundExpense);
        assertEquals("Food", foundExpense.getCategory());

        verify(expenseRepository).findById(1L);
    }

    @Test
    void testUpdateExpense() {

        Expense updatedExpense = new Expense();

        updatedExpense.setTitle("Burger");
        updatedExpense.setAmount(500.0);
        updatedExpense.setCategory("Food");
        updatedExpense.setDate(LocalDate.now());
        updatedExpense.setDescription("Lunch");

        when(expenseRepository.findById(1L))
                .thenReturn(Optional.of(expense));

        when(expenseRepository.save(expense))
                .thenReturn(expense);

        Expense result = expenseService.updateExpense(1L, updatedExpense);

        assertNotNull(result);
        assertEquals("Burger", result.getTitle());
        assertEquals(500.0, result.getAmount());

        verify(expenseRepository).findById(1L);
        verify(expenseRepository).save(expense);
    }

    @Test
    void testDeleteExpense() {

        when(expenseRepository.findById(1L))
                .thenReturn(Optional.of(expense));

        expenseService.deleteExpense(1L);

        verify(expenseRepository).findById(1L);
        verify(expenseRepository).delete(expense);
    }
}