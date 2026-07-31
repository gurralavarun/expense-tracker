package com.example.expense_tracker.repository;
import java.util.List;
import java.util.ArrayList;

import com.example.expense_tracker.model.Expense;
import org.springframework.stereotype.Repository;

@Repository
public class ExpenseRepository {

    private List<Expense> expenses = new ArrayList<>();
    private Long currentId = 1L;

    public Expense addExpense(Expense expense){
        expense.setId(currentId);
        expenses.add(expense);
        currentId++;
        return expense;
    }

    public List<Expense> getAllExpenses(){
        return expenses;
    }

    public List<Expense> getExpensesByCategory(String category){
        List<Expense> filteredExpenses = new ArrayList<>();
        for(Expense expense: expenses){
            if(expense.getCategory().equalsIgnoreCase(category)){
                filteredExpenses.add(expense);
            }
        }

        return filteredExpenses;
    }

    public double getTotalExpenses(){
        double total = 0.0;
        for(Expense expense: expenses){
            total += expense.getAmount();
        }
        return total;
    }

    public double getTotalExpensesByCategory(String category){
        double total = 0.0;
        for(Expense expense:expenses){
            if(expense.getCategory().equalsIgnoreCase(category)){
                total += expense.getAmount();
            }
        }
        return total;
    }

    public boolean deleteExpense(Long id) {
        for (int i = 0; i < expenses.size(); i++) {
            Expense expense = expenses.get(i);
            if (expense.getId().equals(id)) {
                expenses.remove(i);
                return true;
            }
        }
        return false;
    }

}
