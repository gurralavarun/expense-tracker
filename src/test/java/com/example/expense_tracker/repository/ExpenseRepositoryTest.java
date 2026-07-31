package com.example.expense_tracker.repository;

import com.example.expense_tracker.model.Expense;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExpenseRepositoryTest {

    @Test
    void addExpenseTest() {

        ExpenseRepository repository = new ExpenseRepository();

        Expense expense = new Expense(
                "Food",
                250,
                "Personal",
                LocalDate.now()
        );

        Expense savedExpense = repository.addExpense(expense);

        assertNotNull(savedExpense);
        assertEquals(1L, savedExpense.getId());
        assertEquals("Food", savedExpense.getTitle());
    }


    @Test
    void getAllExpensesTest() {

        ExpenseRepository repository = new ExpenseRepository();

        repository.addExpense(
                new Expense("Food", 250, "Personal", LocalDate.now())
        );

        List<Expense> expenses = repository.getAllExpenses();

        assertEquals(1, expenses.size());
        assertEquals("Food", expenses.get(0).getTitle());
    }


    @Test
    void deleteExpenseTest() {

        ExpenseRepository repository = new ExpenseRepository();

        Expense expense = repository.addExpense(
                new Expense("Travel", 500, "Trip", LocalDate.now())
        );

        boolean result = repository.deleteExpense(expense.getId());

        assertTrue(result);
        assertEquals(0, repository.getAllExpenses().size());
    }
}