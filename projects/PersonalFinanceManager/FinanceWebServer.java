import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Web Server for Personal Finance Manager
 */
public class FinanceWebServer {
    private FinanceManager financeManager;
    private HttpServer server;
    
    public FinanceWebServer() throws IOException {
        financeManager = new FinanceManager();
        server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        // Set up routes
        server.createContext("/", new HomeHandler());
        server.createContext("/accounts", new AccountsHandler());
        server.createContext("/transactions", new TransactionsHandler());
        server.createContext("/add-transaction", new AddTransactionHandler());
        server.createContext("/budgets", new BudgetsHandler());
        server.createContext("/reports", new ReportsHandler());
        
        server.setExecutor(null);
    }
    
    public void start() {
        server.start();
        System.out.println("💰 Personal Finance Manager Web Server started!");
        System.out.println("🌐 Open your browser and go to: http://localhost:8080");
        System.out.println("🛑 Press Ctrl+C to stop the server");
    }
    
    // Home page handler
    class HomeHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = generateHomePage();
            sendResponse(exchange, response);
        }
    }
    
    // Accounts handler
    class AccountsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = generateAccountsPage();
            sendResponse(exchange, response);
        }
    }
    
    // Transactions handler
    class TransactionsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = generateTransactionsPage();
            sendResponse(exchange, response);
        }
    }
    
    // Add transaction handler
    class AddTransactionHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if ("POST".equals(exchange.getRequestMethod())) {
                // Handle form submission
                String formData = readRequestBody(exchange);
                Map<String, String> params = parseFormData(formData);
                
                try {
                    Transaction.TransactionType type = Transaction.TransactionType.valueOf(params.get("type"));
                    Transaction.Category category = Transaction.Category.valueOf(params.get("category"));
                    double amount = Double.parseDouble(params.get("amount"));
                    String description = params.get("description");
                    String account = params.get("account");
                    
                    financeManager.addTransaction(type, category, amount, description, account);
                    String response = generateResultPage(true, "Transaction added successfully!");
                    sendResponse(exchange, response);
                } catch (Exception e) {
                    String response = generateResultPage(false, "Error: " + e.getMessage());
                    sendResponse(exchange, response);
                }
            } else {
                // Show add form
                String response = generateAddTransactionPage();
                sendResponse(exchange, response);
            }
        }
    }
    
    // Budgets handler
    class BudgetsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = generateBudgetsPage();
            sendResponse(exchange, response);
        }
    }
    
    // Reports handler
    class ReportsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = generateReportsPage();
            sendResponse(exchange, response);
        }
    }
    
    // Page generators
    private String generateHomePage() {
        double netWorth = financeManager.getTotalNetWorth();
        double totalIncome = financeManager.getTotalIncome();
        double totalExpenses = financeManager.getTotalExpenses();
        List<Transaction> recentTransactions = financeManager.getRecentTransactions(5);
        
        StringBuilder html = new StringBuilder();
        html.append(getHtmlHeader("Personal Finance Manager"));
        html.append(getNavigation());
        
        html.append("<div class='dashboard'>");
        html.append("<h1>💰 Financial Dashboard</h1>");
        
        // Financial summary cards
        html.append("<div class='summary-cards'>");
        html.append("<div class='card " + (netWorth >= 0 ? "positive" : "negative") + "'>");
        html.append("<h3>Net Worth</h3>");
        html.append("<div class='amount'>$" + String.format("%.2f", netWorth) + "</div>");
        html.append("</div>");
        
        html.append("<div class='card positive'>");
        html.append("<h3>Total Income</h3>");
        html.append("<div class='amount'>$" + String.format("%.2f", totalIncome) + "</div>");
        html.append("</div>");
        
        html.append("<div class='card negative'>");
        html.append("<h3>Total Expenses</h3>");
        html.append("<div class='amount'>$" + String.format("%.2f", totalExpenses) + "</div>");
        html.append("</div>");
        html.append("</div>");
        
        // Recent transactions
        html.append("<div class='recent-transactions'>");
        html.append("<h2>📝 Recent Transactions</h2>");
        if (recentTransactions.isEmpty()) {
            html.append("<p>No transactions found. <a href='/add-transaction'>Add your first transaction</a></p>");
        } else {
            html.append("<div class='transaction-list'>");
            for (Transaction transaction : recentTransactions) {
                String typeClass = transaction.getType() == Transaction.TransactionType.INCOME ? "income" : "expense";
                html.append("<div class='transaction-item " + typeClass + "'>");
                html.append("<div class='transaction-desc'>");
                html.append("<strong>" + transaction.getDescription() + "</strong><br>");
                html.append("<small>" + transaction.getCategory() + " • " + transaction.getAccount() + "</small>");
                html.append("</div>");
                html.append("<div class='transaction-amount'>");
                html.append(transaction.getType().getSymbol() + "$" + String.format("%.2f", transaction.getAmount()));
                html.append("</div>");
                html.append("</div>");
            }
            html.append("</div>");
        }
        html.append("</div>");
        
        html.append("</div>");
        html.append(getHtmlFooter());
        
        return html.toString();
    }
    
    private String generateAccountsPage() {
        List<Account> accounts = financeManager.getAllAccounts();
        
        StringBuilder html = new StringBuilder();
        html.append(getHtmlHeader("Accounts"));
        html.append(getNavigation());
        
        html.append("<div class='accounts-page'>");
        html.append("<h1>🏦 Accounts</h1>");
        
        if (accounts.isEmpty()) {
            html.append("<p>No accounts found. The system will create sample accounts automatically.</p>");
        } else {
            html.append("<div class='accounts-grid'>");
            for (Account account : accounts) {
                String balanceClass = account.getBalance() >= 0 ? "positive" : "negative";
                html.append("<div class='account-card " + balanceClass + "'>");
                html.append("<h3>" + account.getName() + "</h3>");
                html.append("<p class='account-type'>" + account.getType().getDisplayName() + "</p>");
                html.append("<div class='balance'>$" + String.format("%.2f", account.getBalance()) + "</div>");
                html.append("<div class='account-stats'>");
                html.append("<small>Transactions: " + account.getTransactions().size() + "</small><br>");
                html.append("<small>Income: $" + String.format("%.2f", account.getTotalIncome()) + "</small><br>");
                html.append("<small>Expenses: $" + String.format("%.2f", account.getTotalExpenses()) + "</small>");
                html.append("</div>");
                html.append("</div>");
            }
            html.append("</div>");
        }
        
        html.append("</div>");
        html.append(getHtmlFooter());
        
        return html.toString();
    }
    
    private String generateTransactionsPage() {
        List<Transaction> transactions = financeManager.getAllTransactions();
        
        StringBuilder html = new StringBuilder();
        html.append(getHtmlHeader("Transactions"));
        html.append(getNavigation());
        
        html.append("<div class='transactions-page'>");
        html.append("<h1>💸 Transactions</h1>");
        html.append("<div class='page-actions'>");
        html.append("<a href='/add-transaction' class='btn btn-primary'>➕ Add Transaction</a>");
        html.append("</div>");
        
        if (transactions.isEmpty()) {
            html.append("<p>No transactions found. <a href='/add-transaction'>Add your first transaction</a></p>");
        } else {
            html.append("<div class='transactions-table'>");
            html.append("<table>");
            html.append("<thead>");
            html.append("<tr><th>Date</th><th>Description</th><th>Category</th><th>Account</th><th>Amount</th></tr>");
            html.append("</thead>");
            html.append("<tbody>");
            
            // Sort by date (newest first)
            transactions.sort((t1, t2) -> t2.getTimestamp().compareTo(t1.getTimestamp()));
            
            for (Transaction transaction : transactions) {
                String typeClass = transaction.getType() == Transaction.TransactionType.INCOME ? "income" : "expense";
                html.append("<tr class='" + typeClass + "'>");
                html.append("<td>" + transaction.getFormattedTimestamp() + "</td>");
                html.append("<td>" + transaction.getDescription() + "</td>");
                html.append("<td>" + transaction.getCategory() + "</td>");
                html.append("<td>" + transaction.getAccount() + "</td>");
                html.append("<td>" + transaction.getType().getSymbol() + "$" + String.format("%.2f", transaction.getAmount()) + "</td>");
                html.append("</tr>");
            }
            
            html.append("</tbody>");
            html.append("</table>");
            html.append("</div>");
        }
        
        html.append("</div>");
        html.append(getHtmlFooter());
        
        return html.toString();
    }
    
    private String generateAddTransactionPage() {
        List<Account> accounts = financeManager.getAllAccounts();
        
        StringBuilder html = new StringBuilder();
        html.append(getHtmlHeader("Add Transaction"));
        html.append(getNavigation());
        
        html.append("<div class='add-transaction-page'>");
        html.append("<h1>➕ Add Transaction</h1>");
        
        html.append("<form method='post' class='transaction-form'>");
        
        // Transaction type
        html.append("<div class='form-group'>");
        html.append("<label>Type:</label>");
        html.append("<select name='type' required>");
        html.append("<option value='INCOME'>💰 Income</option>");
        html.append("<option value='EXPENSE'>💸 Expense</option>");
        html.append("</select>");
        html.append("</div>");
        
        // Category
        html.append("<div class='form-group'>");
        html.append("<label>Category:</label>");
        html.append("<select name='category' required>");
        for (Transaction.Category category : Transaction.Category.values()) {
            html.append("<option value='" + category + "'>" + category + "</option>");
        }
        html.append("</select>");
        html.append("</div>");
        
        // Account
        html.append("<div class='form-group'>");
        html.append("<label>Account:</label>");
        html.append("<select name='account' required>");
        for (Account account : accounts) {
            html.append("<option value='" + account.getName() + "'>" + account.getName() + "</option>");
        }
        html.append("</select>");
        html.append("</div>");
        
        // Amount
        html.append("<div class='form-group'>");
        html.append("<label>Amount:</label>");
        html.append("<input type='number' name='amount' step='0.01' min='0' required>");
        html.append("</div>");
        
        // Description
        html.append("<div class='form-group'>");
        html.append("<label>Description:</label>");
        html.append("<input type='text' name='description' required>");
        html.append("</div>");
        
        html.append("<button type='submit' class='btn btn-primary'>Add Transaction</button>");
        html.append("<a href='/transactions' class='btn btn-secondary'>Cancel</a>");
        
        html.append("</form>");
        html.append("</div>");
        html.append(getHtmlFooter());
        
        return html.toString();
    }
    
    private String generateBudgetsPage() {
        Map<Transaction.Category, Double> budgets = financeManager.getAllBudgets();
        Map<Transaction.Category, FinanceManager.BudgetStatus> budgetStatus = financeManager.getBudgetStatus();
        
        StringBuilder html = new StringBuilder();
        html.append(getHtmlHeader("Budgets"));
        html.append(getNavigation());
        
        html.append("<div class='budgets-page'>");
        html.append("<h1>📋 Budgets</h1>");
        
        if (budgets.isEmpty()) {
            html.append("<p>No budgets set. Budgets help you track spending limits for different categories.</p>");
        } else {
            html.append("<div class='budget-list'>");
            for (Map.Entry<Transaction.Category, Double> entry : budgets.entrySet()) {
                Transaction.Category category = entry.getKey();
                Double budgetAmount = entry.getValue();
                FinanceManager.BudgetStatus status = budgetStatus.get(category);
                
                String statusClass = status.isOverBudget() ? "over-budget" : 
                                   status.getPercentUsed() > 80 ? "warning" : "good";
                
                html.append("<div class='budget-item " + statusClass + "'>");
                html.append("<h3>" + category + "</h3>");
                html.append("<div class='budget-info'>");
                html.append("<div>Budget: $" + String.format("%.2f", budgetAmount) + "</div>");
                html.append("<div>Spent: $" + String.format("%.2f", status.getSpentAmount()) + "</div>");
                html.append("<div>Remaining: $" + String.format("%.2f", status.getRemainingAmount()) + "</div>");
                html.append("</div>");
                html.append("<div class='budget-progress'>");
                html.append("<div class='progress-bar'>");
                html.append("<div class='progress-fill' style='width: " + Math.min(100, status.getPercentUsed()) + "%'></div>");
                html.append("</div>");
                html.append("<div class='progress-text'>" + String.format("%.1f", status.getPercentUsed()) + "% used</div>");
                html.append("</div>");
                html.append("</div>");
            }
            html.append("</div>");
        }
        
        html.append("</div>");
        html.append(getHtmlFooter());
        
        return html.toString();
    }
    
    private String generateReportsPage() {
        String monthlyReport = financeManager.generateMonthlyReport();
        Map<Transaction.Category, Double> spendingByCategory = financeManager.getSpendingByCategory();
        
        StringBuilder html = new StringBuilder();
        html.append(getHtmlHeader("Reports"));
        html.append(getNavigation());
        
        html.append("<div class='reports-page'>");
        html.append("<h1>📈 Reports</h1>");
        
        // Monthly report
        html.append("<div class='report-section'>");
        html.append("<h2>Monthly Report</h2>");
        html.append("<pre class='report-text'>" + monthlyReport + "</pre>");
        html.append("</div>");
        
        // Spending by category
        if (!spendingByCategory.isEmpty()) {
            html.append("<div class='report-section'>");
            html.append("<h2>Spending by Category</h2>");
            html.append("<div class='category-spending'>");
            
            spendingByCategory.entrySet().stream()
                .sorted(Map.Entry.<Transaction.Category, Double>comparingByValue().reversed())
                .forEach(entry -> {
                    html.append("<div class='category-item'>");
                    html.append("<span class='category-name'>" + entry.getKey() + "</span>");
                    html.append("<span class='category-amount'>$" + String.format("%.2f", entry.getValue()) + "</span>");
                    html.append("</div>");
                });
            
            html.append("</div>");
            html.append("</div>");
        }
        
        html.append("</div>");
        html.append(getHtmlFooter());
        
        return html.toString();
    }
    
    private String generateResultPage(boolean success, String message) {
        StringBuilder html = new StringBuilder();
        html.append(getHtmlHeader("Result"));
        html.append(getNavigation());
        
        html.append("<div class='result-page'>");
        html.append("<div class='result-message " + (success ? "success" : "error") + "'>");
        html.append("<h2>" + (success ? "✅" : "❌") + " " + message + "</h2>");
        html.append("<div class='result-actions'>");
        html.append("<a href='/' class='btn btn-primary'>🏠 Dashboard</a>");
        html.append("<a href='/transactions' class='btn btn-secondary'>📝 Transactions</a>");
        html.append("<a href='/add-transaction' class='btn btn-secondary'>➕ Add Another</a>");
        html.append("</div>");
        html.append("</div>");
        html.append("</div>");
        
        html.append("<script>");
        html.append("setTimeout(function() { window.location.href = '/transactions'; }, 3000);");
        html.append("</script>");
        
        html.append(getHtmlFooter());
        return html.toString();
    }
    
    // HTML template methods
    private String getHtmlHeader(String title) {
        return "<!DOCTYPE html><html><head>" +
               "<title>" + title + " - Personal Finance Manager</title>" +
               "<meta charset='UTF-8'>" +
               "<meta name='viewport' content='width=device-width, initial-scale=1.0'>" +
               getCSS() +
               "</head><body>";
    }
    
    private String getHtmlFooter() {
        return "<footer><p>© 2024 Personal Finance Manager - Built with Java</p></footer></body></html>";
    }
    
    private String getNavigation() {
        return "<nav class='navbar'>" +
               "<div class='nav-brand'>💰 Personal Finance Manager</div>" +
               "<div class='nav-links'>" +
               "<a href='/'>🏠 Dashboard</a>" +
               "<a href='/accounts'>🏦 Accounts</a>" +
               "<a href='/transactions'>💸 Transactions</a>" +
               "<a href='/add-transaction'>➕ Add</a>" +
               "<a href='/budgets'>📋 Budgets</a>" +
               "<a href='/reports'>📈 Reports</a>" +
               "</div>" +
               "</nav>";
    }
    
    private String getCSS() {
        return "<style>" +
               "* { margin: 0; padding: 0; box-sizing: border-box; }" +
               "body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background: #f5f7fa; color: #333; line-height: 1.6; }" +
               
               // Navigation
               ".navbar { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; padding: 1rem 2rem; display: flex; justify-content: space-between; align-items: center; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }" +
               ".nav-brand { font-size: 1.5rem; font-weight: bold; }" +
               ".nav-links a { color: white; text-decoration: none; margin: 0 1rem; padding: 0.5rem 1rem; border-radius: 5px; transition: background 0.3s; }" +
               ".nav-links a:hover { background: rgba(255,255,255,0.2); }" +
               
               // Layout
               ".dashboard, .accounts-page, .transactions-page, .add-transaction-page, .budgets-page, .reports-page, .result-page { max-width: 1200px; margin: 2rem auto; padding: 0 2rem; }" +
               
               // Cards
               ".summary-cards { display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 2rem; margin: 2rem 0; }" +
               ".card { background: white; padding: 2rem; border-radius: 10px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); text-align: center; }" +
               ".card h3 { margin-bottom: 1rem; color: #666; }" +
               ".card .amount { font-size: 2rem; font-weight: bold; }" +
               ".card.positive .amount { color: #27ae60; }" +
               ".card.negative .amount { color: #e74c3c; }" +
               
               // Accounts
               ".accounts-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(300px, 1fr)); gap: 2rem; }" +
               ".account-card { background: white; padding: 2rem; border-radius: 10px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); }" +
               ".account-card h3 { margin-bottom: 0.5rem; }" +
               ".account-type { color: #666; margin-bottom: 1rem; }" +
               ".balance { font-size: 1.8rem; font-weight: bold; margin-bottom: 1rem; }" +
               ".account-card.positive .balance { color: #27ae60; }" +
               ".account-card.negative .balance { color: #e74c3c; }" +
               ".account-stats { font-size: 0.9rem; color: #666; }" +
               
               // Transactions
               ".page-actions { margin: 2rem 0; }" +
               ".recent-transactions { background: white; padding: 2rem; border-radius: 10px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); margin: 2rem 0; }" +
               ".transaction-list { margin-top: 1rem; }" +
               ".transaction-item { display: flex; justify-content: space-between; align-items: center; padding: 1rem; border-bottom: 1px solid #eee; }" +
               ".transaction-item:last-child { border-bottom: none; }" +
               ".transaction-item.income { border-left: 4px solid #27ae60; }" +
               ".transaction-item.expense { border-left: 4px solid #e74c3c; }" +
               ".transaction-amount { font-weight: bold; }" +
               ".transaction-item.income .transaction-amount { color: #27ae60; }" +
               ".transaction-item.expense .transaction-amount { color: #e74c3c; }" +
               
               // Tables
               ".transactions-table { background: white; border-radius: 10px; overflow: hidden; box-shadow: 0 4px 6px rgba(0,0,0,0.1); }" +
               "table { width: 100%; border-collapse: collapse; }" +
               "th, td { padding: 1rem; text-align: left; border-bottom: 1px solid #eee; }" +
               "th { background: #f8f9fa; font-weight: 600; }" +
               "tr.income { background: #f8fff8; }" +
               "tr.expense { background: #fff8f8; }" +
               
               // Forms
               ".transaction-form { background: white; padding: 2rem; border-radius: 10px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); max-width: 500px; }" +
               ".form-group { margin-bottom: 1.5rem; }" +
               ".form-group label { display: block; margin-bottom: 0.5rem; font-weight: 600; }" +
               ".form-group input, .form-group select { width: 100%; padding: 0.75rem; border: 1px solid #ddd; border-radius: 5px; font-size: 1rem; }" +
               ".form-group input:focus, .form-group select:focus { outline: none; border-color: #667eea; }" +
               
               // Buttons
               ".btn { display: inline-block; padding: 0.75rem 1.5rem; text-decoration: none; border-radius: 5px; font-weight: 600; text-align: center; cursor: pointer; border: none; font-size: 1rem; transition: all 0.3s; }" +
               ".btn-primary { background: #667eea; color: white; }" +
               ".btn-primary:hover { background: #5a6fd8; }" +
               ".btn-secondary { background: #6c757d; color: white; margin-left: 1rem; }" +
               ".btn-secondary:hover { background: #5a6268; }" +
               
               // Budgets
               ".budget-list { display: grid; gap: 2rem; }" +
               ".budget-item { background: white; padding: 2rem; border-radius: 10px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); }" +
               ".budget-item.good { border-left: 4px solid #27ae60; }" +
               ".budget-item.warning { border-left: 4px solid #f39c12; }" +
               ".budget-item.over-budget { border-left: 4px solid #e74c3c; }" +
               ".budget-info { display: grid; grid-template-columns: repeat(3, 1fr); gap: 1rem; margin: 1rem 0; }" +
               ".progress-bar { background: #eee; height: 10px; border-radius: 5px; overflow: hidden; margin: 1rem 0; }" +
               ".progress-fill { height: 100%; background: #667eea; transition: width 0.3s; }" +
               ".budget-item.warning .progress-fill { background: #f39c12; }" +
               ".budget-item.over-budget .progress-fill { background: #e74c3c; }" +
               ".progress-text { text-align: center; font-weight: 600; }" +
               
               // Reports
               ".report-section { background: white; padding: 2rem; border-radius: 10px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); margin: 2rem 0; }" +
               ".report-text { background: #f8f9fa; padding: 1rem; border-radius: 5px; white-space: pre-wrap; }" +
               ".category-spending { display: grid; gap: 1rem; }" +
               ".category-item { display: flex; justify-content: space-between; padding: 1rem; background: #f8f9fa; border-radius: 5px; }" +
               ".category-amount { font-weight: bold; color: #e74c3c; }" +
               
               // Result page
               ".result-message { text-align: center; background: white; padding: 3rem; border-radius: 10px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); }" +
               ".result-message.success { border-left: 4px solid #27ae60; }" +
               ".result-message.error { border-left: 4px solid #e74c3c; }" +
               ".result-actions { margin-top: 2rem; }" +
               ".result-actions .btn { margin: 0 0.5rem; }" +
               
               // Footer
               "footer { text-align: center; padding: 2rem; color: #666; background: white; margin-top: 3rem; }" +
               
               // Responsive
               "@media (max-width: 768px) {" +
               ".navbar { flex-direction: column; padding: 1rem; }" +
               ".nav-links { margin-top: 1rem; }" +
               ".nav-links a { margin: 0 0.5rem; }" +
               ".dashboard, .accounts-page, .transactions-page, .add-transaction-page, .budgets-page, .reports-page, .result-page { padding: 0 1rem; }" +
               ".summary-cards { grid-template-columns: 1fr; }" +
               ".accounts-grid { grid-template-columns: 1fr; }" +
               ".budget-info { grid-template-columns: 1fr; }" +
               "}" +
               "</style>";
    }
    
    // Utility methods
    private void sendResponse(HttpExchange exchange, String response) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(200, response.getBytes("UTF-8").length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(response.getBytes("UTF-8"));
        }
    }
    
    private String readRequestBody(HttpExchange exchange) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(exchange.getRequestBody()))) {
            StringBuilder body = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                body.append(line);
            }
            return body.toString();
        }
    }
    
    private Map<String, String> parseFormData(String formData) throws IOException {
        Map<String, String> params = new HashMap<>();
        String[] pairs = formData.split("&");
        for (String pair : pairs) {
            String[] keyValue = pair.split("=");
            if (keyValue.length == 2) {
                params.put(URLDecoder.decode(keyValue[0], "UTF-8"), 
                          URLDecoder.decode(keyValue[1], "UTF-8"));
            }
        }
        return params;
    }
    
    public static void main(String[] args) {
        try {
            FinanceWebServer server = new FinanceWebServer();
            server.start();
        } catch (IOException e) {
            System.err.println("Failed to start server: " + e.getMessage());
        }
    }
}