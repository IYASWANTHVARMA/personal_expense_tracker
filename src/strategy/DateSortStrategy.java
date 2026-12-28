package strategy;

import model.Expense;
import java.util.ArrayList;
import java.util.List;

public class DateSortStrategy implements ExpenseSortStrategy {

    @Override
    public List<Expense> sortExpenses(List<Expense> expenses) {

        List<Expense> sortedExpenses = new ArrayList<>(expenses);

        for (int i = 0; i < sortedExpenses.size(); i++) {

            for (int j = i + 1; j < sortedExpenses.size(); j++) {

                if (sortedExpenses.get(i).getDate()
                        .isAfter(sortedExpenses.get(j).getDate())) {

                    Expense temp = sortedExpenses.get(i);

                    sortedExpenses.set(i, sortedExpenses.get(j));

                    sortedExpenses.set(j, temp);
                }
            }
        }

        return sortedExpenses;
    }
}