package service;

import model.Expense;
import model.ExpenseId;
import repository.ExpenseRepository;

import java.util.List;

public class ExpenseService {

    private final ExpenseRepository repository;

    // Constructor
    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    // Add expense
    public void addExpense(Expense expense) {
        repository.addExpense(expense);
    }

    // Get all expenses
    public List<Expense> getAllExpenses() {
        return repository.getAllExpenses();
    }

    // Find expense
    public Expense findExpense(ExpenseId id) {
        return repository.findExpense(id);
    }

    // Delete expense
    public void deleteExpense(ExpenseId id) {
        repository.deleteExpense(id);
    }
}