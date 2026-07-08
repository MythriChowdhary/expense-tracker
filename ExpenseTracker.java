import java.util.*;

/**
 * ExpenseTracker
 * A console-based application to track income, expenses, and balance,
 * with category-wise summaries and input validation.
 *
 * Author: Kandlagunta Mytri
 */
public class ExpenseTracker {

    // Represents a single income or expense entry
    static class Transaction {
        String type;       // "INCOME" or "EXPENSE"
        String category;
        double amount;
        String note;

        Transaction(String type, String category, double amount, String note) {
            this.type = type;
            this.category = category;
            this.amount = amount;
            this.note = note;
        }
    }

    private static final List<Transaction> transactions = new ArrayList<>();
    private static final String[] EXPENSE_CATEGORIES = {
            "Food", "Transport", "Bills", "Entertainment", "Shopping", "Other"
    };
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("        EXPENSE TRACKER (Console)       ");
        System.out.println("=========================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readMenuChoice(1, 6);

            switch (choice) {
                case 1 -> addIncome();
                case 2 -> addExpense();
                case 3 -> showBalance();
                case 4 -> showSummaryByCategory();
                case 5 -> showAllTransactions();
                case 6 -> {
                    System.out.println("Goodbye! Your session data was not saved.");
                    running = false;
                }
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Add Income");
        System.out.println("2. Add Expense");
        System.out.println("3. View Balance");
        System.out.println("4. View Summary by Category");
        System.out.println("5. View All Transactions");
        System.out.println("6. Exit");
        System.out.print("Choose an option (1-6): ");
    }

    // ---------- Core actions ----------

    private static void addIncome() {
        double amount = readValidAmount("Enter income amount: ");
        System.out.print("Enter a short note (e.g., 'Stipend', 'Gift'): ");
        String note = scanner.nextLine().trim();
        transactions.add(new Transaction("INCOME", "Income", amount, note.isEmpty() ? "-" : note));
        System.out.printf("Added income of %.2f.%n", amount);
    }

    private static void addExpense() {
        String category = chooseCategory();
        double amount = readValidAmount("Enter expense amount: ");
        System.out.print("Enter a short note (e.g., 'Lunch', 'Bus fare'): ");
        String note = scanner.nextLine().trim();
        transactions.add(new Transaction("EXPENSE", category, amount, note.isEmpty() ? "-" : note));
        System.out.printf("Added expense of %.2f under '%s'.%n", amount, category);
    }

    private static void showBalance() {
        double income = 0, expense = 0;
        for (Transaction t : transactions) {
            if (t.type.equals("INCOME")) income += t.amount;
            else expense += t.amount;
        }
        double balance = income - expense;

        System.out.println("\n--- BALANCE SUMMARY ---");
        System.out.printf("Total Income : %.2f%n", income);
        System.out.printf("Total Expense: %.2f%n", expense);
        System.out.printf("Balance      : %.2f%n", balance);

        if (balance < 0) {
            System.out.println("Warning: your expenses exceed your income.");
        }
    }

    private static void showSummaryByCategory() {
        Map<String, Double> categoryTotals = new LinkedHashMap<>();
        for (String cat : EXPENSE_CATEGORIES) categoryTotals.put(cat, 0.0);

        double totalExpense = 0;
        for (Transaction t : transactions) {
            if (t.type.equals("EXPENSE")) {
                categoryTotals.merge(t.category, t.amount, Double::sum);
                totalExpense += t.amount;
            }
        }

        System.out.println("\n--- EXPENSE SUMMARY BY CATEGORY ---");
        if (totalExpense == 0) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
            double amt = entry.getValue();
            double pct = (amt / totalExpense) * 100;
            System.out.printf("%-14s: %8.2f  (%.1f%%)%n", entry.getKey(), amt, pct);
        }
        System.out.printf("%-14s: %8.2f%n", "TOTAL", totalExpense);
    }

    private static void showAllTransactions() {
        System.out.println("\n--- ALL TRANSACTIONS ---");
        if (transactions.isEmpty()) {
            System.out.println("No transactions recorded yet.");
            return;
        }
        System.out.printf("%-4s %-8s %-14s %10s   %s%n", "#", "TYPE", "CATEGORY", "AMOUNT", "NOTE");
        int i = 1;
        for (Transaction t : transactions) {
            System.out.printf("%-4d %-8s %-14s %10.2f   %s%n", i++, t.type, t.category, t.amount, t.note);
        }
    }

    // ---------- Input validation helpers ----------

    private static String chooseCategory() {
        System.out.println("Choose a category:");
        for (int i = 0; i < EXPENSE_CATEGORIES.length; i++) {
            System.out.printf("  %d. %s%n", i + 1, EXPENSE_CATEGORIES[i]);
        }
        System.out.print("Enter choice (1-" + EXPENSE_CATEGORIES.length + "): ");
        int choice = readMenuChoice(1, EXPENSE_CATEGORIES.length);
        return EXPENSE_CATEGORIES[choice - 1];
    }

    /**
     * Reads an integer menu choice within [min, max], reprompting on
     * non-numeric or out-of-range input.
     */
    private static int readMenuChoice(int min, int max) {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value < min || value > max) {
                    System.out.printf("Please enter a number between %d and %d: ", min, max);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Invalid input, please enter a number: ");
            }
        }
    }

    /**
     * Reads a positive amount, rejecting negative numbers and non-numeric input.
     */
    private static double readValidAmount(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (value <= 0) {
                    System.out.println("Amount must be greater than zero. Try again.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount, please enter a numeric value (e.g., 250.50).");
            }
        }
    }
}
