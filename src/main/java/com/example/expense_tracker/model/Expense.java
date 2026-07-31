package com.example.expense_tracker.model;
import java.time.LocalDate;
public class Expense {

    private Long id;
    private String title;
    private double amount;
    private String category;
    private LocalDate date;

    public Expense(){
    }

    public Expense(String title, double amount, String category, LocalDate date){
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public LocalDate getDate() {
        return date;
    }
}
