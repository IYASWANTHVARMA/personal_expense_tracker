 package service;

import model.Expense;
import model.Money;
import model.Category;

import java.util.List;

public class SummaryService {

    private final ExpenseService expenseService;

    // Constructor
    public SummaryService(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    // Calculate total expenses
    public Money getTotalExpenses() {

        List<Expense> expenses = expenseService.getAllExpenses();

        Money total = new Money(0, "INR");

        for (Expense expense : expenses) {
            total = total.add(expense.getAmount());
        }

        return total;
    }

    // Calculate category-wise expenses
    public Money getCategoryTotal(Category category) {

        List<Expense> expenses = expenseService.getAllExpenses();

        Money total = new Money(0, "INR");

        for (Expense expense : expenses) {

            if (expense.getCategory() == category) {
                total = total.add(expense.getAmount());
            }
        }

        return total;
    }
}