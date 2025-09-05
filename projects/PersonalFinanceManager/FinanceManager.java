import java.util.*;
import java.util.stream.Collectors;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.*;
import java.nio.file.*;

/**
 * Core Finance Management System
 * Demonstrates: Advanced Collections, File I/O, Exception Handling, 
 * Stream API, Lambda Expressions, Generics
 */
public class FinanceManager {
    
    private final Map<String, Account> accounts;
    private final List<Transaction> allTransactions;
    private final String dataFile;
    
    // Budget tracking
    private final Map<Transaction.Category, Double> budgets;
    
    // Goals tracking
    private final Map<String, SavingsGoal> savingsGoals;
    
    public FinanceManager() {
        this.accounts = new HashMap<>();
        this.allTransactions = new ArrayList<>();
        this.budgets = new EnumMap<>(Transaction.Category.class);
        this.savingsGoals = new HashMap<>();
        this.dataFile = "finance_data.txt";
        
        // Load existing data
        loadData();
    }
    
    // Account Management
    public void createAccount(String name, Account.AccountType type, double initialBalance) {
        if (accounts.containsKey(name)) {
            throw new IllegalArgumentException("Account with name '" + name + "' already exists");
        }
        
        Account account = new Account(name, type, initialBalance);
        accounts.put(name, account);
        
        // Add initial balance as transaction if not zero
        if (initialBalance != 0) {
            Transaction initialTransaction = new Transaction(
                initialBalance > 0 ? Transaction.TransactionType.INCOME : Transaction.TransactionType.EXPENSE,
                Transaction.Category.OTHER_INCOME,
                Math.abs(initialBalance),
                "Initial Balance",
                name
            );
            addTransaction(initialTransaction);
        }
        
        saveData();
    }
    
    public Account getAccount(String name) {
        return accounts.get(name);
    }
    
    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }
    
    public void deleteAccount(String name) {
        if (!accounts.containsKey(name)) {
            throw new IllegalArgumentException("Account not found: " + name);
        }
        
        // Remove all transactions for this account
        allTransactions.removeIf(t -> t.getAccount().equals(name));
        accounts.remove(name);
        saveData();
    }
    
    // Transaction Management
    public void addTransaction(Transaction transaction) {
        String accountName = transaction.getAccount();
        Account account = accounts.get(accountName);
        
        if (account == null) {
            throw new IllegalArgumentException("Account not found: " + accountName);
        }
        
        account.addTransaction(transaction);
        allTransactions.add(transaction);
        allTransactions.sort(Transaction::compareTo);
        
        saveData();
    }
    
    public void addTransaction(Transaction.TransactionType type, Transaction.Category category,
                             double amount, String description, String accountName) {
        Transaction transaction = new Transaction(type, category, amount, description, accountName);
        addTransaction(transaction);
    }
    
    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(allTransactions);
    }
    
    public List<Transaction> getRecentTransactions(int count) {
        return allTransactions.stream()
            .sorted((t1, t2) -> t2.getTimestamp().compareTo(t1.getTimestamp()))
            .limit(count)
            .collect(Collectors.toList());
    }
    
    // Financial Analytics
    public double getTotalNetWorth() {
        return accounts.values().stream()
            .mapToDouble(Account::getBalance)
            .sum();
    }
    
    public double getTotalIncome() {
        return allTransactions.stream()
            .filter(t -> t.getType() == Transaction.TransactionType.INCOME)
            .mapToDouble(Transaction::getAmount)
            .sum();
    }
    
    public double getTotalExpenses() {
        return allTransactions.stream()
            .filter(t -> t.getType() == Transaction.TransactionType.EXPENSE)
            .mapToDouble(Transaction::getAmount)
            .sum();
    }
    
    public Map<Transaction.Category, Double> getSpendingByCategory() {
        return allTransactions.stream()
            .filter(t -> t.getType() == Transaction.TransactionType.EXPENSE)
            .collect(Collectors.groupingBy(
                Transaction::getCategory,
                Collectors.summingDouble(Transaction::getAmount)
            ));
    }
    
    public Map<String, Double> getSpendingByAccount() {
        return allTransactions.stream()
            .filter(t -> t.getType() == Transaction.TransactionType.EXPENSE)
            .collect(Collectors.groupingBy(
                Transaction::getAccount,
                Collectors.summingDouble(Transaction::getAmount)
            ));
    }
    
    // Budget Management
    public void setBudget(Transaction.Category category, double amount) {
        budgets.put(category, amount);
        saveData();
    }
    
    public Optional<Double> getBudget(Transaction.Category category) {
        return Optional.ofNullable(budgets.get(category));
    }
    
    public Map<Transaction.Category, Double> getAllBudgets() {
        return new EnumMap<>(budgets);
    }
    
    public Map<Transaction.Category, BudgetStatus> getBudgetStatus() {
        Map<Transaction.Category, Double> spending = getSpendingByCategory();
        Map<Transaction.Category, BudgetStatus> status = new EnumMap<>(Transaction.Category.class);
        
        budgets.forEach((category, budgetAmount) -> {
            double spent = spending.getOrDefault(category, 0.0);
            double remaining = budgetAmount - spent;
            double percentUsed = (spent / budgetAmount) * 100;
            
            status.put(category, new BudgetStatus(budgetAmount, spent, remaining, percentUsed));
        });
        
        return status;
    }
    
    // Savings Goals
    public void addSavingsGoal(String name, double targetAmount, LocalDateTime targetDate) {
        savingsGoals.put(name, new SavingsGoal(name, targetAmount, targetDate));
        saveData();
    }
    
    public void updateSavingsGoalProgress(String name, double amount) {
        SavingsGoal goal = savingsGoals.get(name);
        if (goal != null) {
            goal.addProgress(amount);
            saveData();
        }
    }
    
    public Map<String, SavingsGoal> getAllSavingsGoals() {
        return new HashMap<>(savingsGoals);
    }
    
    // Search and Filter
    public List<Transaction> searchTransactions(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return allTransactions.stream()
            .filter(t -> t.getDescription().toLowerCase().contains(lowerKeyword) ||
                        t.getCategory().toString().toLowerCase().contains(lowerKeyword))
            .collect(Collectors.toList());
    }
    
    public List<Transaction> getTransactionsInDateRange(LocalDateTime start, LocalDateTime end) {
        return allTransactions.stream()
            .filter(t -> !t.getTimestamp().isBefore(start) && !t.getTimestamp().isAfter(end))
            .collect(Collectors.toList());
    }
    
    // Reports
    public String generateMonthlyReport() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime monthStart = now.withDayOfMonth(1).withHour(0).withMinute(0).withSecond(0);
        
        List<Transaction> monthlyTransactions = getTransactionsInDateRange(monthStart, now);
        
        double monthlyIncome = monthlyTransactions.stream()
            .filter(t -> t.getType() == Transaction.TransactionType.INCOME)
            .mapToDouble(Transaction::getAmount)
            .sum();
            
        double monthlyExpenses = monthlyTransactions.stream()
            .filter(t -> t.getType() == Transaction.TransactionType.EXPENSE)
            .mapToDouble(Transaction::getAmount)
            .sum();
        
        Map<Transaction.Category, Double> categorySpending = monthlyTransactions.stream()
            .filter(t -> t.getType() == Transaction.TransactionType.EXPENSE)
            .collect(Collectors.groupingBy(
                Transaction::getCategory,
                Collectors.summingDouble(Transaction::getAmount)
            ));
        
        StringBuilder report = new StringBuilder();
        report.append("=== MONTHLY FINANCIAL REPORT ===\n");
        report.append("Month: ").append(now.format(DateTimeFormatter.ofPattern("MMMM yyyy"))).append("\n\n");
        report.append(String.format("Total Income: $%.2f\n", monthlyIncome));
        report.append(String.format("Total Expenses: $%.2f\n", monthlyExpenses));
        report.append(String.format("Net Income: $%.2f\n\n", monthlyIncome - monthlyExpenses));
        
        report.append("Spending by Category:\n");
        categorySpending.entrySet().stream()
            .sorted(Map.Entry.<Transaction.Category, Double>comparingByValue().reversed())
            .forEach(entry -> report.append(String.format("  %s: $%.2f\n", 
                entry.getKey(), entry.getValue())));
        
        return report.toString();
    }
    
    // Data Persistence
    private void saveData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(dataFile))) {
            // Save accounts
            writer.println("ACCOUNTS");
            for (Account account : accounts.values()) {
                writer.printf("%s|%s|%.2f\n", 
                    account.getName(), account.getType(), account.getBalance());
            }
            
            // Save transactions
            writer.println("TRANSACTIONS");
            for (Transaction transaction : allTransactions) {
                writer.printf("%d|%s|%s|%s|%.2f|%s|%s\n",
                    transaction.getId(), transaction.getTimestamp(),
                    transaction.getType(), transaction.getCategory(),
                    transaction.getAmount(), transaction.getDescription(),
                    transaction.getAccount());
            }
            
            // Save budgets
            writer.println("BUDGETS");
            budgets.forEach((category, amount) -> 
                writer.printf("%s|%.2f\n", category, amount));
                
        } catch (IOException e) {
            System.err.println("Error saving data: " + e.getMessage());
        }
    }
    
    private void loadData() {
        if (!Files.exists(Paths.get(dataFile))) {
            return; // No data file exists yet
        }
        
        try (Scanner scanner = new Scanner(new File(dataFile))) {
            String section = "";
            
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                
                if (line.equals("ACCOUNTS") || line.equals("TRANSACTIONS") || line.equals("BUDGETS")) {
                    section = line;
                    continue;
                }
                
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\|");
                
                switch (section) {
                    case "ACCOUNTS":
                        if (parts.length >= 3) {
                            String name = parts[0];
                            Account.AccountType type = Account.AccountType.valueOf(parts[1]);
                            double balance = Double.parseDouble(parts[2]);
                            accounts.put(name, new Account(name, type, balance));
                        }
                        break;
                        
                    case "BUDGETS":
                        if (parts.length >= 2) {
                            Transaction.Category category = Transaction.Category.valueOf(parts[0]);
                            double amount = Double.parseDouble(parts[1]);
                            budgets.put(category, amount);
                        }
                        break;
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading data: " + e.getMessage());
        }
    }
    
    // Helper classes
    public static class BudgetStatus {
        private final double budgetAmount;
        private final double spentAmount;
        private final double remainingAmount;
        private final double percentUsed;
        
        public BudgetStatus(double budgetAmount, double spentAmount, 
                           double remainingAmount, double percentUsed) {
            this.budgetAmount = budgetAmount;
            this.spentAmount = spentAmount;
            this.remainingAmount = remainingAmount;
            this.percentUsed = percentUsed;
        }
        
        public double getBudgetAmount() { return budgetAmount; }
        public double getSpentAmount() { return spentAmount; }
        public double getRemainingAmount() { return remainingAmount; }
        public double getPercentUsed() { return percentUsed; }
        
        public boolean isOverBudget() { return remainingAmount < 0; }
        
        @Override
        public String toString() {
            return String.format("Budget: $%.2f, Spent: $%.2f, Remaining: $%.2f (%.1f%% used)",
                budgetAmount, spentAmount, remainingAmount, percentUsed);
        }
    }
    
    public static class SavingsGoal {
        private final String name;
        private final double targetAmount;
        private final LocalDateTime targetDate;
        private double currentAmount;
        
        public SavingsGoal(String name, double targetAmount, LocalDateTime targetDate) {
            this.name = name;
            this.targetAmount = targetAmount;
            this.targetDate = targetDate;
            this.currentAmount = 0.0;
        }
        
        public void addProgress(double amount) {
            this.currentAmount += amount;
        }
        
        public String getName() { return name; }
        public double getTargetAmount() { return targetAmount; }
        public double getCurrentAmount() { return currentAmount; }
        public LocalDateTime getTargetDate() { return targetDate; }
        
        public double getPercentComplete() {
            return (currentAmount / targetAmount) * 100;
        }
        
        public boolean isCompleted() {
            return currentAmount >= targetAmount;
        }
        
        @Override
        public String toString() {
            return String.format("%s: $%.2f / $%.2f (%.1f%% complete)",
                name, currentAmount, targetAmount, getPercentComplete());
        }
    }
}