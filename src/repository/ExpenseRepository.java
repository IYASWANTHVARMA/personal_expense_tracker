package repository;

import model.Expense;
import model.ExpenseId;
import java.util.List;

public interface ExpenseRepository {

    void addExpense(Expense expense);

    List<Expense> getAllExpenses();

    Expense findExpense(ExpenseId id);

    void deleteExpense(ExpenseId id);

}