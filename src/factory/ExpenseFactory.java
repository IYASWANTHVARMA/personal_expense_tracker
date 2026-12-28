package factory;

import model.Expense;
import model.ExpenseId;
import model.Money;
import model.Category;

import java.time.LocalDate;

public class ExpenseFactory {

    public static Expense createExpense(String id, String description,
            long amount, Category category, LocalDate date) {

        return new Expense(
                new ExpenseId(id),
                description,
                new Money(amount, "INR"),
                category,
                date
        );
    }
}