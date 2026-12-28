package app;

import model.Category;
import model.Expense;

import repository.ExpenseRepository;
import repository.InMemoryExpenseRepository;

import service.ExpenseService;
import service.SummaryService;

import strategy.ExpenseSortStrategy;
import strategy.AmountSortStrategy;
import strategy.DateSortStrategy;

import factory.ExpenseFactory;

import exceptions.InvalidExpenseException;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        try {

            // Creating repository
            ExpenseRepository repository = new InMemoryExpenseRepository();

            // Creating service
            ExpenseService expenseService = new ExpenseService(repository);

            // Creating summary service
            SummaryService summaryService = new SummaryService(expenseService);

            // Creating expenses using Factory
            Expense expense1 = ExpenseFactory.createExpense(
                    "EXP001", "Lunch", 20000,
                    Category.FOOD, LocalDate.now()
            );

            Expense expense2 = ExpenseFactory.createExpense(
                    "EXP002", "Dinner", 30000,
                    Category.FOOD, LocalDate.now()
            );

            Expense expense3 = ExpenseFactory.createExpense(
                    "EXP003", "Bus Ticket", 5000,
                    Category.TRAVEL, LocalDate.now()
            );

            Expense expense4 = ExpenseFactory.createExpense(
                    "EXP004", "Movie", 30000,
                    Category.ENTERTAINMENT, LocalDate.now()
            );

            // Adding expenses
            expenseService.addExpense(expense1);
            expenseService.addExpense(expense2);
            expenseService.addExpense(expense3);
            expenseService.addExpense(expense4);

            // Display all expenses
            System.out.println("----- ALL EXPENSES -----");

            for (Expense expense : expenseService.getAllExpenses()) {
                System.out.println(expense);
                System.out.println();
            }

            // Display total expenses
            System.out.println("----- TOTAL EXPENSES -----");

            System.out.println(summaryService.getTotalExpenses());

            // Display category-wise expenses
            System.out.println("\n----- CATEGORY WISE EXPENSES -----");

            System.out.println("Food: " +
                    summaryService.getCategoryTotal(Category.FOOD));

            System.out.println("Travel: " +
                    summaryService.getCategoryTotal(Category.TRAVEL));

            System.out.println("Entertainment: " +
                    summaryService.getCategoryTotal(Category.ENTERTAINMENT));

            // Sort expenses by amount
            System.out.println("\n----- EXPENSES SORTED BY AMOUNT -----");

            ExpenseSortStrategy amountStrategy = new AmountSortStrategy();

            for (Expense expense : amountStrategy.sortExpenses(expenseService.getAllExpenses())) {
                System.out.println(expense);
                System.out.println();
            }

            // Sort expenses by date
            System.out.println("\n----- EXPENSES SORTED BY DATE -----");

            ExpenseSortStrategy dateStrategy = new DateSortStrategy();

            for (Expense expense : dateStrategy.sortExpenses(expenseService.getAllExpenses())) {
                System.out.println(expense);
                System.out.println();
            }

        } catch (InvalidExpenseException e) {

            System.out.println("Invalid Expense: " + e.getMessage());

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}