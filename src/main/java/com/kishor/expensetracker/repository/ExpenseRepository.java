package com.kishor.expensetracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kishor.expensetracker.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

}