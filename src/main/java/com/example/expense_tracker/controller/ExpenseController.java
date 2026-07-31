package com.example.expense_tracker.controller;

import org.springframework.web.bind.annotation.*;
import com.example.expense_tracker.service.ExpenseService;
import com.example.expense_tracker.model.Expense;

import java.util.List;

@RestController
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping("/expenses")
    public Expense addExpense(@RequestBody Expense expense){
            return expenseService.addExpense(expense);
    }

    @GetMapping("/expenses")
    public List<Expense> getAllExpenses(){
        return expenseService.getAllExpenses();
    }

    @GetMapping("/expenses/category")
    public List<Expense> getExpensesByCategory(@RequestParam String category){
        return expenseService.getExpensesByCategory(category);
    }

    @GetMapping("/expenses/total")
    public double getTotalExpenses(){
        return expenseService.getTotalExpenses();
    }

    @GetMapping("/expenses/total/category")
    public double getTotalExpensesByCategory(@RequestParam String category){
        return expenseService.getTotalExpensesByCategory(category);
    }

    @DeleteMapping("/expenses/{id}")
    public boolean deleteExpense(@PathVariable Long id){
        return expenseService.deleteExpense(id);
    }

}
