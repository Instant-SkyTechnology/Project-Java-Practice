// Expense.java
// This class represents a single expense record in the system.

public class Expense {

    // Variables to store expense information
    private String category;
    private double amount;
    private String note;

    // Constructor to create a new expense
    public Expense(String category, double amount, String note) {
        this.category = category;
        this.amount = amount;
        this.note = note;
    }

    // Returns the amount of the expense
    public double getAmount() {
        return amount;
    }

    // Converts the expense to a format suitable for saving to a file
    public String toFileString() {
        return category + "," + amount + "," + note;
    }

    // Creates an Expense object from a line read from a file
    public static Expense fromFileString(String line) {
        String[] p = line.split(",");
        return new Expense(p[0], Double.parseDouble(p[1]), p[2]);
    }

    // Returns a user-friendly string representation of the expense
    public String toString() {
        return category + " - $" + amount + " (" + note + ")";
    }
}