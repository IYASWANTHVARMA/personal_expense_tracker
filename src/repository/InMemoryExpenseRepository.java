package repository;

import model.Expense;
import model.ExpenseId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InMemoryExpenseRepository implements ExpenseRepository {

    private final List<Expense> expenses = new ArrayList<>();

    // Add expense
    @Override
    public void addExpense(Expense expense) {

        if (expense == null) {
            throw new IllegalArgumentException("Expense cannot be null");
        }

        if (findExpense(expense.getId()) != null) {
            throw new IllegalArgumentException("Expense already exists");
        }

        expenses.add(expense);
    }

    // Get all expenses
    @Override
    public List<Expense> getAllExpenses() {

        return Collections.unmodifiableList(new ArrayList<>(expenses));
    }

    // Find expense using ID
    @Override
    public Expense findExpense(ExpenseId id) {

        for (Expense expense : expenses) {

            if (expense.getId().equals(id)) {
                return expense;
            }
        }

        return null;
    }

    // Delete expense
    @Override
    public void deleteExpense(ExpenseId id) {

        Expense expense = findExpense(id);

        if (expense != null) {
            expenses.remove(expense);
        }
    }
}