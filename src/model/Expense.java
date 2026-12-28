package model;

import java.time.LocalDate;

public final class Expense {

    private final ExpenseId id;
    private final String description;
    private final Money amount;
    private final Category category;
    private final LocalDate date;

    // Constructor
    public Expense(ExpenseId id, String description, Money amount,
                   Category category, LocalDate date) {

        if (id == null) {
            throw new IllegalArgumentException("Expense ID cannot be null");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }

        if (amount == null || amount.getAmountInMinorUnits() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null");
        }

        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }

        this.id = id;
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    // Getters
    public ExpenseId getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public Money getAmount() {
        return amount;
    }

    public Category getCategory() {
        return category;
    }

    public LocalDate getDate() {
        return date;
    }

    // Display expense
    @Override
    public String toString() {

        return "Expense ID: " + id +
                "\nDescription: " + description +
                "\nAmount: " + amount +
                "\nCategory: " + category +
                "\nDate: " + date;
    }
}