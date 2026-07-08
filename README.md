# Expense Tracker (Java)

A console-based expense tracker built in Java. Tracks income, expenses, and running balance across multiple categories, with input validation and category-wise spending summaries.

## Features
- Add income and categorized expenses (Food, Transport, Bills, Entertainment, Shopping, Other)
- View total income, total expense, and current balance
- Category-wise expense summary with percentage breakdown
- Full transaction history view
- Input validation: rejects negative amounts and non-numeric input, reprompting until valid

## Tech
- Java (no external dependencies — uses only `java.util`)

## How to run

```bash
javac ExpenseTracker.java
java ExpenseTracker
```

## Example session

```
=========================================
        EXPENSE TRACKER (Console)       
=========================================

--- MENU ---
1. Add Income
2. Add Expense
3. View Balance
4. View Summary by Category
5. View All Transactions
6. Exit
Choose an option (1-6): 1
Enter income amount: 15000
Enter a short note (e.g., 'Stipend', 'Gift'): Stipend
Added income of 15000.00.
```

## Notes
- Data is stored in memory only for the current session (no file/database persistence yet).
- Possible future additions: save/load transactions from a file, monthly summaries, budget limits per category.

## Author
Kandlagunta Mytri
