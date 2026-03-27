// CSE 310 Module 2
// Expense Tracker Program
// Demonstrates Java fundamentals including classes, loops,
// conditionals, ArrayList collections, and file input/output.

// Main.java
// This class contains the main program and user menu.

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create manager object to control expenses
        ExpenseManager manager = new ExpenseManager();

        // Load previously saved expenses from file
        try {
            manager.load("expenses.txt");
        } catch (Exception e) {
            // Ignore errors if file doesn't exist
        }

        // Main program loop (runs until user exits)
        while (true) {

            // Display menu options
            System.out.println("\nExpense Tracker");
            System.out.println("1 Add Expense");
            System.out.println("2 Show Expenses");
            System.out.println("3 Show Total");
            System.out.println("4 Save");
            System.out.println("5 Exit");

            System.out.print("Choice: ");
            int c = sc.nextInt();
            sc.nextLine(); // clear input buffer

            // Conditional statements to handle user choice
            if (c == 1) {

                // Collect expense details from user
                System.out.print("Category: ");
                String cat = sc.nextLine();

                System.out.print("Amount: ");
                double amt = sc.nextDouble();
                sc.nextLine();

                System.out.print("Note: ");
                String note = sc.nextLine();

                // Add expense to the system
                manager.addExpense(cat, amt, note);

            } else if (c == 2) {
                // Display all expenses
                manager.listExpenses();
            } else if (c == 3) {
                // Display total spending
                manager.showTotal();
            } else if (c == 4) {

                // Save expenses to file
                try {
                    manager.save("expenses.txt");
                    System.out.println("Saved!");
                } catch (Exception e) {
                    System.out.println("Error saving file.");
                }

            } else if (c == 5) {
                // Exit program
                break;
            }
        }

        // Close scanner to prevent resource leak
        sc.close();
    }
}