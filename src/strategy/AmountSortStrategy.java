package strategy;

import model.Expense;
import java.util.ArrayList;
import java.util.List;

public class AmountSortStrategy implements ExpenseSortStrategy {

    @Override
    public List<Expense> sortExpenses(List<Expense> expenses) {

        List<Expense> sortedExpenses = new ArrayList<>(expenses);

        for (int i = 0; i < sortedExpenses.size(); i++) {

            for (int j = i + 1; j < sortedExpenses.size(); j++) {

                if (sortedExpenses.get(i).getAmount().getAmountInMinorUnits()
                        > sortedExpenses.get(j).getAmount().getAmountInMinorUnits()) {

                    Expense temp = sortedExpenses.get(i);

                    sortedExpenses.set(i, sortedExpenses.get(j));

                    sortedExpenses.set(j, temp);
                }
            }
        }

        return sortedExpenses;
    }
}