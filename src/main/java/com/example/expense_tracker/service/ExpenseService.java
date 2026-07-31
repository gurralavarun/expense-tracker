package com.example.expense_tracker.service;
import com.example.expense_tracker.repository.ExpenseRepository;
import com.example.expense_tracker.model.Expense;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ExpenseService {
    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public Expense addExpense(Expense expense){
         return expenseRepository.addExpense(expense);
    }

    public List<Expense> getAllExpenses(){
        return expenseRepository.getAllExpenses();
    }

    public List<Expense> getExpensesByCategory(String category){
        return expenseRepository.getExpensesByCategory(category);
    }

    public double getTotalExpenses(){
        return expenseRepository.getTotalExpenses();
    }

    public double getTotalExpensesByCategory(String category){
        return expenseRepository.getTotalExpensesByCategory(category);
    }

    public boolean deleteExpense(Long id){
        return expenseRepository.deleteExpense(id);
    }

}
