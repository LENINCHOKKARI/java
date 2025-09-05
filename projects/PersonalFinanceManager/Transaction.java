import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Represents a financial transaction with all necessary details
 * Demonstrates: OOP, Encapsulation, Enums, Comparable interface
 */
public class Transaction implements Comparable<Transaction> {
    
    public enum TransactionType {
        INCOME("Income", "+"),
        EXPENSE("Expense", "-"),
        TRANSFER("Transfer", "↔");
        
        private final String displayName;
        private final String symbol;
        
        TransactionType(String displayName, String symbol) {
            this.displayName = displayName;
            this.symbol = symbol;
        }
        
        public String getDisplayName() { return displayName; }
        public String getSymbol() { return symbol; }
    }
    
    public enum Category {
        // Income categories
        SALARY, FREELANCE, INVESTMENT, GIFT, OTHER_INCOME,
        
        // Expense categories
        FOOD, TRANSPORT, ENTERTAINMENT, UTILITIES, RENT, 
        HEALTHCARE, EDUCATION, SHOPPING, TRAVEL, OTHER_EXPENSE
    }
    
    private static int nextId = 1;
    
    private final int id;
    private final LocalDateTime timestamp;
    private final TransactionType type;
    private final Category category;
    private final double amount;
    private final String description;
    private final String account;
    
    // Constructor
    public Transaction(TransactionType type, Category category, double amount, 
                      String description, String account) {
        this.id = nextId++;
        this.timestamp = LocalDateTime.now();
        this.type = type;
        this.category = category;
        this.amount = Math.abs(amount); // Ensure positive amount
        this.description = description;
        this.account = account;
    }
    
    // Getters
    public int getId() { return id; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public TransactionType getType() { return type; }
    public Category getCategory() { return category; }
    public double getAmount() { return amount; }
    public String getDescription() { return description; }
    public String getAccount() { return account; }
    
    // Get signed amount (negative for expenses)
    public double getSignedAmount() {
        return type == TransactionType.EXPENSE ? -amount : amount;
    }
    
    // Formatted display methods
    public String getFormattedAmount() {
        return String.format("$%.2f", amount);
    }
    
    public String getFormattedTimestamp() {
        return timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }
    
    // Comparable implementation for sorting
    @Override
    public int compareTo(Transaction other) {
        return this.timestamp.compareTo(other.timestamp);
    }
    
    // Object methods
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Transaction that = (Transaction) obj;
        return id == that.id;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return String.format("[%d] %s %s%s - %s (%s) - %s", 
            id, getFormattedTimestamp(), type.getSymbol(), 
            getFormattedAmount(), description, category, account);
    }
    
    // Detailed string representation
    public String toDetailedString() {
        return String.format("""
            Transaction ID: %d
            Date/Time: %s
            Type: %s
            Category: %s
            Amount: %s%s
            Description: %s
            Account: %s
            """, 
            id, getFormattedTimestamp(), type.getDisplayName(), 
            category, type.getSymbol(), getFormattedAmount(), 
            description, account);
    }
}