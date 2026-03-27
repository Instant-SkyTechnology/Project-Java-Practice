// ExpenseManager.java
// This class manages the list of expenses and performs operations on them.

import java.util.*;
import java.io.*;

public class ExpenseManager {

    // Java Collection Framework requirement
    // ArrayList stores all expense objects
    private ArrayList<Expense> expenses = new ArrayList<>();

    // Adds a new expense to the list
    public void addExpense(String category, double amount, String note) {
        expenses.add(new Expense(category, amount, note));
    }

    // Displays all expenses recorded
    public void listExpenses() {

        // Conditional to check if list is empty
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }

        // Loop through each expense and display it
        for (Expense e : expenses) {
            System.out.println(e);
        }
    }

    // Calculates and displays the total spending
    public void showTotal() {

        double total = 0;

        // Expression + loop to calculate total
        for (Expense e : expenses) {
            total += e.getAmount();
        }

        System.out.println("Total spent: $" + total);
    }

    // Saves all expenses to a file
    public void save(String file) throws Exception {

        PrintWriter out = new PrintWriter(file);

        // Loop through expenses and write each one to file
        for (Expense e : expenses) {
            out.println(e.toFileString());
        }

        out.close();
    }

    // Loads expenses from a file
    public void load(String file) throws Exception {

        File f = new File(file);

        // If file doesn't exist, simply return
        if (!f.exists())
            return;

        Scanner sc = new Scanner(f);

        // Loop through each line in the file
        while (sc.hasNextLine()) {

            // Convert line into an Expense object
            expenses.add(Expense.fromFileString(sc.nextLine()));
        }

        sc.close();
    }
}