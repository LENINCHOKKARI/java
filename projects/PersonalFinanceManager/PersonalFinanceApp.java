import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Main Application with Advanced Console Interface
 * Demonstrates: Exception Handling, Input Validation, Menu Systems,
 * User Experience Design, Method Organization
 */
public class PersonalFinanceApp {
    
    private final FinanceManager financeManager;
    private final Scanner scanner;
    private final DateTimeFormatter dateFormatter;
    
    // ANSI Color codes for better UI
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";
    private static final String PURPLE = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";
    private static final String WHITE = "\u001B[37m";
    
    public PersonalFinanceApp() {
        this.financeManager = new FinanceManager();
        this.scanner = new Scanner(System.in);
        this.dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        
        // Add some sample data if no accounts exist
        if (financeManager.getAllAccounts().isEmpty()) {
            initializeSampleData();
        }
    }
    
    public static void main(String[] args) {
        PersonalFinanceApp app = new PersonalFinanceApp();
        app.run();
    }
    
    public void run() {
        printWelcome();
        
        while (true) {
            try {
                printMainMenu();
                int choice = getIntInput("Enter your choice: ");
                
                switch (choice) {
                    case 1 -> showDashboard();
                    case 2 -> manageAccounts();
                    case 3 -> manageTransactions();
                    case 4 -> manageBudgets();
                    case 5 -> manageSavingsGoals();
                    case 6 -> generateReports();
                    case 7 -> searchAndFilter();
                    case 8 -> showSettings();
                    case 9 -> {
                        printColored("Thank you for using Personal Finance Manager!", GREEN);
                        return;
                    }
                    default -> printColored("Invalid choice. Please try again.", RED);
                }
                
                if (choice != 9) {
                    System.out.println("\nPress Enter to continue...");
                    scanner.nextLine();
                }
                
            } catch (Exception e) {
                printColored("An error occurred: " + e.getMessage(), RED);
                scanner.nextLine(); // Clear any remaining input
            }
        }
    }
    
    private void printWelcome() {
        clearScreen();
        System.out.println(CYAN + """
            ╔══════════════════════════════════════════════════════════════╗
            ║                                                              ║
            ║            🏦 PERSONAL FINANCE MANAGER 💰                    ║
            ║                                                              ║
            ║              Take Control of Your Money!                     ║
            ║                                                              ║
            ╚══════════════════════════════════════════════════════════════╝
            """ + RESET);
    }
    
    private void printMainMenu() {
        clearScreen();
        System.out.println(BLUE + "╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                        MAIN MENU                            ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║  1. 📊 Dashboard & Overview                                  ║");
        System.out.println("║  2. 🏦 Manage Accounts                                       ║");
        System.out.println("║  3. 💸 Manage Transactions                                   ║");
        System.out.println("║  4. 📋 Manage Budgets                                        ║");
        System.out.println("║  5. 🎯 Savings Goals                                         ║");
        System.out.println("║  6. 📈 Reports & Analytics                                   ║");
        System.out.println("║  7. 🔍 Search & Filter                                       ║");
        System.out.println("║  8. ⚙️  Settings                                             ║");
        System.out.println("║  9. 🚪 Exit                                                  ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝" + RESET);
    }
    
    private void showDashboard() {
        clearScreen();
        printSectionHeader("📊 FINANCIAL DASHBOARD");
        
        // Net Worth
        double netWorth = financeManager.getTotalNetWorth();
        printColored(String.format("💰 Total Net Worth: $%.2f", netWorth), 
                    netWorth >= 0 ? GREEN : RED);
        
        // Income vs Expenses
        double totalIncome = financeManager.getTotalIncome();
        double totalExpenses = financeManager.getTotalExpenses();
        System.out.printf("📈 Total Income: %s$%.2f%s\n", GREEN, totalIncome, RESET);
        System.out.printf("📉 Total Expenses: %s$%.2f%s\n", RED, totalExpenses, RESET);
        System.out.printf("💵 Net Income: %s$%.2f%s\n", 
                         totalIncome - totalExpenses >= 0 ? GREEN : RED, 
                         totalIncome - totalExpenses, RESET);
        
        System.out.println();
        
        // Account Balances
        System.out.println(YELLOW + "🏦 ACCOUNT BALANCES:" + RESET);
        List<Account> accounts = financeManager.getAllAccounts();
        if (accounts.isEmpty()) {
            System.out.println("   No accounts found. Create an account to get started!");
        } else {
            accounts.forEach(account -> {
                String color = account.getBalance() >= 0 ? GREEN : RED;
                System.out.printf("   %s%s%s\n", color, account, RESET);
            });
        }
        
        System.out.println();
        
        // Recent Transactions
        System.out.println(YELLOW + "📝 RECENT TRANSACTIONS:" + RESET);
        List<Transaction> recentTransactions = financeManager.getRecentTransactions(5);
        if (recentTransactions.isEmpty()) {
            System.out.println("   No transactions found.");
        } else {
            recentTransactions.forEach(transaction -> {
                String color = transaction.getType() == Transaction.TransactionType.INCOME ? GREEN : RED;
                System.out.printf("   %s%s%s\n", color, transaction, RESET);
            });
        }
        
        // Budget Alerts
        System.out.println();
        showBudgetAlerts();
    }
    
    private void manageAccounts() {
        while (true) {
            clearScreen();
            printSectionHeader("🏦 ACCOUNT MANAGEMENT");
            
            System.out.println("1. Create New Account");
            System.out.println("2. View All Accounts");
            System.out.println("3. View Account Details");
            System.out.println("4. Delete Account");
            System.out.println("5. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1 -> createAccount();
                case 2 -> viewAllAccounts();
                case 3 -> viewAccountDetails();
                case 4 -> deleteAccount();
                case 5 -> { return; }
                default -> printColored("Invalid choice.", RED);
            }
            
            if (choice != 5) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }
    
    private void createAccount() {
        System.out.println("\n" + CYAN + "Creating New Account:" + RESET);
        
        String name = getStringInput("Account name: ");
        
        // Check if account already exists
        if (financeManager.getAccount(name) != null) {
            printColored("Account with this name already exists!", RED);
            return;
        }
        
        System.out.println("\nAccount Types:");
        Account.AccountType[] types = Account.AccountType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.printf("%d. %s\n", i + 1, types[i].getDisplayName());
        }
        
        int typeChoice = getIntInput("Select account type: ") - 1;
        if (typeChoice < 0 || typeChoice >= types.length) {
            printColored("Invalid account type.", RED);
            return;
        }
        
        double initialBalance = getDoubleInput("Initial balance: $");
        
        try {
            financeManager.createAccount(name, types[typeChoice], initialBalance);
            printColored("Account created successfully!", GREEN);
        } catch (Exception e) {
            printColored("Error creating account: " + e.getMessage(), RED);
        }
    }
    
    private void viewAllAccounts() {
        System.out.println("\n" + CYAN + "All Accounts:" + RESET);
        List<Account> accounts = financeManager.getAllAccounts();
        
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        
        accounts.forEach(account -> {
            String color = account.getBalance() >= 0 ? GREEN : RED;
            System.out.printf("%s%s%s\n", color, account, RESET);
        });
    }
    
    private void viewAccountDetails() {
        String accountName = getStringInput("Enter account name: ");
        Account account = financeManager.getAccount(accountName);
        
        if (account == null) {
            printColored("Account not found.", RED);
            return;
        }
        
        System.out.println("\n" + CYAN + "Account Details:" + RESET);
        System.out.println(account.getSummary());
        
        // Show recent transactions for this account
        List<Transaction> recentTransactions = account.getRecentTransactions(10);
        if (!recentTransactions.isEmpty()) {
            System.out.println("Recent Transactions:");
            recentTransactions.forEach(transaction -> {
                String color = transaction.getType() == Transaction.TransactionType.INCOME ? GREEN : RED;
                System.out.printf("  %s%s%s\n", color, transaction, RESET);
            });
        }
    }
    
    private void deleteAccount() {
        String accountName = getStringInput("Enter account name to delete: ");
        
        if (financeManager.getAccount(accountName) == null) {
            printColored("Account not found.", RED);
            return;
        }
        
        String confirmation = getStringInput("Are you sure? This will delete all transactions. (yes/no): ");
        if (confirmation.equalsIgnoreCase("yes")) {
            try {
                financeManager.deleteAccount(accountName);
                printColored("Account deleted successfully.", GREEN);
            } catch (Exception e) {
                printColored("Error deleting account: " + e.getMessage(), RED);
            }
        }
    }
    
    private void manageTransactions() {
        while (true) {
            clearScreen();
            printSectionHeader("💸 TRANSACTION MANAGEMENT");
            
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View All Transactions");
            System.out.println("4. View Recent Transactions");
            System.out.println("5. Search Transactions");
            System.out.println("6. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1 -> addTransaction(Transaction.TransactionType.INCOME);
                case 2 -> addTransaction(Transaction.TransactionType.EXPENSE);
                case 3 -> viewAllTransactions();
                case 4 -> viewRecentTransactions();
                case 5 -> searchTransactions();
                case 6 -> { return; }
                default -> printColored("Invalid choice.", RED);
            }
            
            if (choice != 6) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }
    
    private void addTransaction(Transaction.TransactionType type) {
        System.out.println("\n" + CYAN + "Adding " + type.getDisplayName() + ":" + RESET);
        
        // Select account
        List<Account> accounts = financeManager.getAllAccounts();
        if (accounts.isEmpty()) {
            printColored("No accounts available. Create an account first.", RED);
            return;
        }
        
        System.out.println("Select Account:");
        for (int i = 0; i < accounts.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, accounts.get(i));
        }
        
        int accountChoice = getIntInput("Account: ") - 1;
        if (accountChoice < 0 || accountChoice >= accounts.size()) {
            printColored("Invalid account selection.", RED);
            return;
        }
        
        String accountName = accounts.get(accountChoice).getName();
        
        // Select category
        System.out.println("\nSelect Category:");
        Transaction.Category[] categories = Transaction.Category.values();
        List<Transaction.Category> relevantCategories = Arrays.stream(categories)
            .filter(cat -> isRelevantCategory(cat, type))
            .toList();
        
        for (int i = 0; i < relevantCategories.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, relevantCategories.get(i));
        }
        
        int categoryChoice = getIntInput("Category: ") - 1;
        if (categoryChoice < 0 || categoryChoice >= relevantCategories.size()) {
            printColored("Invalid category selection.", RED);
            return;
        }
        
        Transaction.Category category = relevantCategories.get(categoryChoice);
        double amount = getDoubleInput("Amount: $");
        String description = getStringInput("Description: ");
        
        try {
            financeManager.addTransaction(type, category, amount, description, accountName);
            printColored("Transaction added successfully!", GREEN);
        } catch (Exception e) {
            printColored("Error adding transaction: " + e.getMessage(), RED);
        }
    }
    
    private boolean isRelevantCategory(Transaction.Category category, Transaction.TransactionType type) {
        String categoryName = category.name();
        if (type == Transaction.TransactionType.INCOME) {
            return categoryName.contains("INCOME") || 
                   categoryName.equals("SALARY") || 
                   categoryName.equals("FREELANCE") || 
                   categoryName.equals("INVESTMENT") || 
                   categoryName.equals("GIFT");
        } else {
            return categoryName.contains("EXPENSE") || 
                   (!categoryName.contains("INCOME") && 
                    !categoryName.equals("SALARY") && 
                    !categoryName.equals("FREELANCE") && 
                    !categoryName.equals("INVESTMENT") && 
                    !categoryName.equals("GIFT"));
        }
    }
    
    private void viewAllTransactions() {
        System.out.println("\n" + CYAN + "All Transactions:" + RESET);
        List<Transaction> transactions = financeManager.getAllTransactions();
        
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        
        // Sort by date (newest first)
        transactions.sort((t1, t2) -> t2.getTimestamp().compareTo(t1.getTimestamp()));
        
        transactions.forEach(transaction -> {
            String color = transaction.getType() == Transaction.TransactionType.INCOME ? GREEN : RED;
            System.out.printf("%s%s%s\n", color, transaction, RESET);
        });
    }
    
    private void viewRecentTransactions() {
        int count = getIntInput("Number of recent transactions to show: ");
        List<Transaction> transactions = financeManager.getRecentTransactions(count);
        
        System.out.println("\n" + CYAN + "Recent Transactions:" + RESET);
        transactions.forEach(transaction -> {
            String color = transaction.getType() == Transaction.TransactionType.INCOME ? GREEN : RED;
            System.out.printf("%s%s%s\n", color, transaction, RESET);
        });
    }
    
    private void searchTransactions() {
        String keyword = getStringInput("Enter search keyword: ");
        List<Transaction> results = financeManager.searchTransactions(keyword);
        
        System.out.println("\n" + CYAN + "Search Results:" + RESET);
        if (results.isEmpty()) {
            System.out.println("No transactions found matching '" + keyword + "'");
        } else {
            results.forEach(transaction -> {
                String color = transaction.getType() == Transaction.TransactionType.INCOME ? GREEN : RED;
                System.out.printf("%s%s%s\n", color, transaction, RESET);
            });
        }
    }
    
    private void manageBudgets() {
        while (true) {
            clearScreen();
            printSectionHeader("📋 BUDGET MANAGEMENT");
            
            System.out.println("1. Set Budget");
            System.out.println("2. View All Budgets");
            System.out.println("3. View Budget Status");
            System.out.println("4. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1 -> setBudget();
                case 2 -> viewAllBudgets();
                case 3 -> viewBudgetStatus();
                case 4 -> { return; }
                default -> printColored("Invalid choice.", RED);
            }
            
            if (choice != 4) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }
    
    private void setBudget() {
        System.out.println("\n" + CYAN + "Set Budget:" + RESET);
        
        System.out.println("Select Category:");
        Transaction.Category[] categories = Transaction.Category.values();
        List<Transaction.Category> expenseCategories = Arrays.stream(categories)
            .filter(cat -> !isRelevantCategory(cat, Transaction.TransactionType.INCOME))
            .toList();
        
        for (int i = 0; i < expenseCategories.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, expenseCategories.get(i));
        }
        
        int categoryChoice = getIntInput("Category: ") - 1;
        if (categoryChoice < 0 || categoryChoice >= expenseCategories.size()) {
            printColored("Invalid category selection.", RED);
            return;
        }
        
        Transaction.Category category = expenseCategories.get(categoryChoice);
        double amount = getDoubleInput("Budget amount: $");
        
        financeManager.setBudget(category, amount);
        printColored("Budget set successfully!", GREEN);
    }
    
    private void viewAllBudgets() {
        System.out.println("\n" + CYAN + "All Budgets:" + RESET);
        Map<Transaction.Category, Double> budgets = financeManager.getAllBudgets();
        
        if (budgets.isEmpty()) {
            System.out.println("No budgets set.");
            return;
        }
        
        budgets.forEach((category, amount) -> 
            System.out.printf("%s: $%.2f\n", category, amount));
    }
    
    private void viewBudgetStatus() {
        System.out.println("\n" + CYAN + "Budget Status:" + RESET);
        Map<Transaction.Category, FinanceManager.BudgetStatus> status = financeManager.getBudgetStatus();
        
        if (status.isEmpty()) {
            System.out.println("No budgets set.");
            return;
        }
        
        status.forEach((category, budgetStatus) -> {
            String color = budgetStatus.isOverBudget() ? RED : GREEN;
            System.out.printf("%s%s: %s%s\n", color, category, budgetStatus, RESET);
        });
    }
    
    private void showBudgetAlerts() {
        Map<Transaction.Category, FinanceManager.BudgetStatus> status = financeManager.getBudgetStatus();
        List<Map.Entry<Transaction.Category, FinanceManager.BudgetStatus>> alerts = status.entrySet().stream()
            .filter(entry -> entry.getValue().getPercentUsed() > 80)
            .toList();
        
        if (!alerts.isEmpty()) {
            System.out.println(YELLOW + "⚠️  BUDGET ALERTS:" + RESET);
            alerts.forEach(entry -> {
                String color = entry.getValue().isOverBudget() ? RED : YELLOW;
                System.out.printf("   %s%s: %.1f%% used%s\n", 
                    color, entry.getKey(), entry.getValue().getPercentUsed(), RESET);
            });
        }
    }
    
    private void manageSavingsGoals() {
        while (true) {
            clearScreen();
            printSectionHeader("🎯 SAVINGS GOALS");
            
            System.out.println("1. Add Savings Goal");
            System.out.println("2. Update Goal Progress");
            System.out.println("3. View All Goals");
            System.out.println("4. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1 -> addSavingsGoal();
                case 2 -> updateGoalProgress();
                case 3 -> viewAllGoals();
                case 4 -> { return; }
                default -> printColored("Invalid choice.", RED);
            }
            
            if (choice != 4) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }
    
    private void addSavingsGoal() {
        System.out.println("\n" + CYAN + "Add Savings Goal:" + RESET);
        
        String name = getStringInput("Goal name: ");
        double targetAmount = getDoubleInput("Target amount: $");
        
        System.out.println("Target date (yyyy-MM-dd HH:mm): ");
        String dateStr = scanner.nextLine();
        
        try {
            LocalDateTime targetDate = LocalDateTime.parse(dateStr, dateFormatter);
            financeManager.addSavingsGoal(name, targetAmount, targetDate);
            printColored("Savings goal added successfully!", GREEN);
        } catch (DateTimeParseException e) {
            printColored("Invalid date format. Use yyyy-MM-dd HH:mm", RED);
        }
    }
    
    private void updateGoalProgress() {
        Map<String, FinanceManager.SavingsGoal> goals = financeManager.getAllSavingsGoals();
        
        if (goals.isEmpty()) {
            printColored("No savings goals found.", RED);
            return;
        }
        
        System.out.println("\n" + CYAN + "Select Goal to Update:" + RESET);
        List<String> goalNames = new ArrayList<>(goals.keySet());
        for (int i = 0; i < goalNames.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, goals.get(goalNames.get(i)));
        }
        
        int choice = getIntInput("Goal: ") - 1;
        if (choice < 0 || choice >= goalNames.size()) {
            printColored("Invalid selection.", RED);
            return;
        }
        
        String goalName = goalNames.get(choice);
        double amount = getDoubleInput("Amount to add: $");
        
        financeManager.updateSavingsGoalProgress(goalName, amount);
        printColored("Goal progress updated!", GREEN);
    }
    
    private void viewAllGoals() {
        System.out.println("\n" + CYAN + "All Savings Goals:" + RESET);
        Map<String, FinanceManager.SavingsGoal> goals = financeManager.getAllSavingsGoals();
        
        if (goals.isEmpty()) {
            System.out.println("No savings goals found.");
            return;
        }
        
        goals.values().forEach(goal -> {
            String color = goal.isCompleted() ? GREEN : YELLOW;
            System.out.printf("%s%s%s\n", color, goal, RESET);
        });
    }
    
    private void generateReports() {
        while (true) {
            clearScreen();
            printSectionHeader("📈 REPORTS & ANALYTICS");
            
            System.out.println("1. Monthly Report");
            System.out.println("2. Spending by Category");
            System.out.println("3. Account Summary");
            System.out.println("4. Income vs Expenses Chart");
            System.out.println("5. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1 -> showMonthlyReport();
                case 2 -> showSpendingByCategory();
                case 3 -> showAccountSummary();
                case 4 -> showIncomeExpenseChart();
                case 5 -> { return; }
                default -> printColored("Invalid choice.", RED);
            }
            
            if (choice != 5) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }
    
    private void showMonthlyReport() {
        System.out.println("\n" + financeManager.generateMonthlyReport());
    }
    
    private void showSpendingByCategory() {
        System.out.println("\n" + CYAN + "Spending by Category:" + RESET);
        Map<Transaction.Category, Double> spending = financeManager.getSpendingByCategory();
        
        if (spending.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }
        
        spending.entrySet().stream()
            .sorted(Map.Entry.<Transaction.Category, Double>comparingByValue().reversed())
            .forEach(entry -> System.out.printf("%s: $%.2f\n", entry.getKey(), entry.getValue()));
    }
    
    private void showAccountSummary() {
        System.out.println("\n" + CYAN + "Account Summary:" + RESET);
        List<Account> accounts = financeManager.getAllAccounts();
        
        accounts.forEach(account -> {
            System.out.println(account.getSummary());
            System.out.println("─".repeat(50));
        });
    }
    
    private void showIncomeExpenseChart() {
        System.out.println("\n" + CYAN + "Income vs Expenses (Simple Chart):" + RESET);
        
        double income = financeManager.getTotalIncome();
        double expenses = financeManager.getTotalExpenses();
        
        if (income == 0 && expenses == 0) {
            System.out.println("No data available.");
            return;
        }
        
        double maxAmount = Math.max(income, expenses);
        int maxBars = 50;
        
        int incomeBars = (int) ((income / maxAmount) * maxBars);
        int expenseBars = (int) ((expenses / maxAmount) * maxBars);
        
        System.out.printf("Income   [%s%s%s] $%.2f\n", 
            GREEN, "█".repeat(incomeBars), RESET, income);
        System.out.printf("Expenses [%s%s%s] $%.2f\n", 
            RED, "█".repeat(expenseBars), RESET, expenses);
    }
    
    private void searchAndFilter() {
        while (true) {
            clearScreen();
            printSectionHeader("🔍 SEARCH & FILTER");
            
            System.out.println("1. Search by Keyword");
            System.out.println("2. Filter by Date Range");
            System.out.println("3. Filter by Category");
            System.out.println("4. Filter by Account");
            System.out.println("5. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1 -> searchByKeyword();
                case 2 -> filterByDateRange();
                case 3 -> filterByCategory();
                case 4 -> filterByAccount();
                case 5 -> { return; }
                default -> printColored("Invalid choice.", RED);
            }
            
            if (choice != 5) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }
    
    private void searchByKeyword() {
        String keyword = getStringInput("Enter search keyword: ");
        List<Transaction> results = financeManager.searchTransactions(keyword);
        displayTransactionResults(results, "Search Results for '" + keyword + "'");
    }
    
    private void filterByDateRange() {
        System.out.println("Enter date range (yyyy-MM-dd HH:mm):");
        
        try {
            String startStr = getStringInput("Start date: ");
            String endStr = getStringInput("End date: ");
            
            LocalDateTime start = LocalDateTime.parse(startStr, dateFormatter);
            LocalDateTime end = LocalDateTime.parse(endStr, dateFormatter);
            
            List<Transaction> results = financeManager.getTransactionsInDateRange(start, end);
            displayTransactionResults(results, "Transactions from " + startStr + " to " + endStr);
            
        } catch (DateTimeParseException e) {
            printColored("Invalid date format. Use yyyy-MM-dd HH:mm", RED);
        }
    }
    
    private void filterByCategory() {
        System.out.println("Select Category:");
        Transaction.Category[] categories = Transaction.Category.values();
        
        for (int i = 0; i < categories.length; i++) {
            System.out.printf("%d. %s\n", i + 1, categories[i]);
        }
        
        int choice = getIntInput("Category: ") - 1;
        if (choice < 0 || choice >= categories.length) {
            printColored("Invalid selection.", RED);
            return;
        }
        
        Transaction.Category category = categories[choice];
        List<Transaction> results = financeManager.getAllTransactions().stream()
            .filter(t -> t.getCategory() == category)
            .toList();
        
        displayTransactionResults(results, "Transactions in category: " + category);
    }
    
    private void filterByAccount() {
        List<Account> accounts = financeManager.getAllAccounts();
        
        if (accounts.isEmpty()) {
            printColored("No accounts found.", RED);
            return;
        }
        
        System.out.println("Select Account:");
        for (int i = 0; i < accounts.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, accounts.get(i).getName());
        }
        
        int choice = getIntInput("Account: ") - 1;
        if (choice < 0 || choice >= accounts.size()) {
            printColored("Invalid selection.", RED);
            return;
        }
        
        String accountName = accounts.get(choice).getName();
        List<Transaction> results = accounts.get(choice).getTransactions();
        
        displayTransactionResults(results, "Transactions for account: " + accountName);
    }
    
    private void displayTransactionResults(List<Transaction> transactions, String title) {
        System.out.println("\n" + CYAN + title + ":" + RESET);
        
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        
        // Sort by date (newest first)
        transactions.sort((t1, t2) -> t2.getTimestamp().compareTo(t1.getTimestamp()));
        
        transactions.forEach(transaction -> {
            String color = transaction.getType() == Transaction.TransactionType.INCOME ? GREEN : RED;
            System.out.printf("%s%s%s\n", color, transaction, RESET);
        });
        
        System.out.printf("\nTotal: %d transactions\n", transactions.size());
    }
    
    private void showSettings() {
        clearScreen();
        printSectionHeader("⚙️ SETTINGS");
        
        System.out.println("1. Export Data");
        System.out.println("2. Import Sample Data");
        System.out.println("3. Clear All Data");
        System.out.println("4. About");
        System.out.println("5. Back to Main Menu");
        
        int choice = getIntInput("Enter your choice: ");
        
        switch (choice) {
            case 1 -> exportData();
            case 2 -> importSampleData();
            case 3 -> clearAllData();
            case 4 -> showAbout();
            case 5 -> { return; }
            default -> printColored("Invalid choice.", RED);
        }
        
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    private void exportData() {
        // This would implement data export functionality
        printColored("Export functionality would be implemented here.", YELLOW);
        printColored("Data is automatically saved to finance_data.txt", GREEN);
    }
    
    private void importSampleData() {
        String confirmation = getStringInput("This will add sample data. Continue? (yes/no): ");
        if (confirmation.equalsIgnoreCase("yes")) {
            initializeSampleData();
            printColored("Sample data imported successfully!", GREEN);
        }
    }
    
    private void clearAllData() {
        String confirmation = getStringInput("This will delete ALL data. Are you sure? (yes/no): ");
        if (confirmation.equalsIgnoreCase("yes")) {
            // This would implement data clearing
            printColored("Clear data functionality would be implemented here.", YELLOW);
        }
    }
    
    private void showAbout() {
        System.out.println("\n" + CYAN + "About Personal Finance Manager:" + RESET);
        System.out.println("""
            Version: 1.0
            
            This application demonstrates advanced Java concepts including:
            • Object-Oriented Programming (OOP)
            • Collections Framework
            • Stream API and Lambda Expressions
            • Exception Handling
            • File I/O Operations
            • Enums and Interfaces
            • Generics
            • Date/Time API
            
            Created as a comprehensive Java learning project.
            """);
    }
    
    // Utility Methods
    private void initializeSampleData() {
        try {
            // Create sample accounts if they don't exist
            if (financeManager.getAccount("Checking") == null) {
                financeManager.createAccount("Checking", Account.AccountType.CHECKING, 2500.00);
            }
            if (financeManager.getAccount("Savings") == null) {
                financeManager.createAccount("Savings", Account.AccountType.SAVINGS, 10000.00);
            }
            if (financeManager.getAccount("Credit Card") == null) {
                financeManager.createAccount("Credit Card", Account.AccountType.CREDIT_CARD, -1200.00);
            }
            
            // Add sample transactions
            financeManager.addTransaction(Transaction.TransactionType.INCOME, 
                Transaction.Category.SALARY, 3500.00, "Monthly Salary", "Checking");
            financeManager.addTransaction(Transaction.TransactionType.EXPENSE, 
                Transaction.Category.RENT, 1200.00, "Monthly Rent", "Checking");
            financeManager.addTransaction(Transaction.TransactionType.EXPENSE, 
                Transaction.Category.FOOD, 150.00, "Groceries", "Checking");
            financeManager.addTransaction(Transaction.TransactionType.EXPENSE, 
                Transaction.Category.TRANSPORT, 80.00, "Gas", "Credit Card");
            financeManager.addTransaction(Transaction.TransactionType.INCOME, 
                Transaction.Category.FREELANCE, 500.00, "Web Design Project", "Checking");
            
            // Set sample budgets
            financeManager.setBudget(Transaction.Category.FOOD, 400.00);
            financeManager.setBudget(Transaction.Category.TRANSPORT, 200.00);
            financeManager.setBudget(Transaction.Category.ENTERTAINMENT, 150.00);
            
            // Add sample savings goal
            financeManager.addSavingsGoal("Emergency Fund", 5000.00, 
                LocalDateTime.now().plusMonths(6));
            financeManager.updateSavingsGoalProgress("Emergency Fund", 1500.00);
            
        } catch (Exception e) {
            // Sample data might already exist, ignore errors
        }
    }
    
    private void clearScreen() {
        // Simple screen clearing (works on most terminals)
        System.out.print("\033[2J\033[H");
    }
    
    private void printSectionHeader(String title) {
        System.out.println(BLUE + "╔" + "═".repeat(title.length() + 2) + "╗");
        System.out.println("║ " + title + " ║");
        System.out.println("╚" + "═".repeat(title.length() + 2) + "╝" + RESET);
        System.out.println();
    }
    
    private void printColored(String message, String color) {
        System.out.println(color + message + RESET);
    }
    
    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                printColored("Please enter a valid number.", RED);
            }
        }
    }
    
    private double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                printColored("Please enter a valid number.", RED);
            }
        }
    }
    
    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}