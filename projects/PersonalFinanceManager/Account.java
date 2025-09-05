import java.util.*;
import java.util.stream.Collectors;
import java.time.LocalDateTime;

/**
 * Represents a financial account (checking, savings, credit card, etc.)
 * Demonstrates: Collections, Stream API, Lambda expressions
 */
public class Account {
    
    public enum AccountType {
        CHECKING("Checking Account"),
        SAVINGS("Savings Account"),
        CREDIT_CARD("Credit Card"),
        INVESTMENT("Investment Account"),
        CASH("Cash");
        
        private final String displayName;
        
        AccountType(String displayName) {
            this.displayName = displayName;
        }
        
        public String getDisplayName() { return displayName; }
    }
    
    private final String name;
    private final AccountType type;
    private double balance;
    private final List<Transaction> transactions;
    private final LocalDateTime createdDate;
    
    public Account(String name, AccountType type, double initialBalance) {
        this.name = name;
        this.type = type;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
        this.createdDate = java.time.LocalDateTime.now();
    }
    
    // Getters
    public String getName() { return name; }
    public AccountType getType() { return type; }
    public double getBalance() { return balance; }
    public List<Transaction> getTransactions() { return new ArrayList<>(transactions); }
    public java.time.LocalDateTime getCreatedDate() { return createdDate; }
    
    // Add transaction and update balance
    public void addTransaction(Transaction transaction) {
        if (!transaction.getAccount().equals(this.name)) {
            throw new IllegalArgumentException("Transaction account doesn't match this account");
        }
        
        transactions.add(transaction);
        balance += transaction.getSignedAmount();
        
        // Sort transactions by timestamp
        transactions.sort(Transaction::compareTo);
    }
    
    // Get transactions by type
    public List<Transaction> getTransactionsByType(Transaction.TransactionType type) {
        return transactions.stream()
            .filter(t -> t.getType() == type)
            .collect(Collectors.toList());
    }
    
    // Get transactions by category
    public List<Transaction> getTransactionsByCategory(Transaction.Category category) {
        return transactions.stream()
            .filter(t -> t.getCategory() == category)
            .collect(Collectors.toList());
    }
    
    // Get transactions in date range
    public List<Transaction> getTransactionsInRange(java.time.LocalDateTime start, 
                                                   java.time.LocalDateTime end) {
        return transactions.stream()
            .filter(t -> !t.getTimestamp().isBefore(start) && !t.getTimestamp().isAfter(end))
            .collect(Collectors.toList());
    }
    
    // Calculate total income
    public double getTotalIncome() {
        return transactions.stream()
            .filter(t -> t.getType() == Transaction.TransactionType.INCOME)
            .mapToDouble(Transaction::getAmount)
            .sum();
    }
    
    // Calculate total expenses
    public double getTotalExpenses() {
        return transactions.stream()
            .filter(t -> t.getType() == Transaction.TransactionType.EXPENSE)
            .mapToDouble(Transaction::getAmount)
            .sum();
    }
    
    // Get spending by category
    public Map<Transaction.Category, Double> getSpendingByCategory() {
        return transactions.stream()
            .filter(t -> t.getType() == Transaction.TransactionType.EXPENSE)
            .collect(Collectors.groupingBy(
                Transaction::getCategory,
                Collectors.summingDouble(Transaction::getAmount)
            ));
    }
    
    // Get recent transactions
    public List<Transaction> getRecentTransactions(int count) {
        return transactions.stream()
            .sorted((t1, t2) -> t2.getTimestamp().compareTo(t1.getTimestamp()))
            .limit(count)
            .collect(Collectors.toList());
    }
    
    // Account summary
    public String getSummary() {
        return String.format("""
            Account: %s (%s)
            Balance: $%.2f
            Total Transactions: %d
            Total Income: $%.2f
            Total Expenses: $%.2f
            Created: %s
            """,
            name, type.getDisplayName(), balance, transactions.size(),
            getTotalIncome(), getTotalExpenses(),
            createdDate.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd"))
        );
    }
    
    @Override
    public String toString() {
        return String.format("%s (%s): $%.2f", name, type.getDisplayName(), balance);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Account account = (Account) obj;
        return Objects.equals(name, account.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}