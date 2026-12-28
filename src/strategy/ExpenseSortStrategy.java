package strategy;

import model.Expense;
import java.util.List;

public interface ExpenseSortStrategy {

    List<Expense> sortExpenses(List<Expense> expenses);
}
