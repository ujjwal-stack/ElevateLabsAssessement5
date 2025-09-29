import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a bank account with basic operations
 * Implements core banking functionalities with transaction history
 */
public class Account {
    private static int accountCounter = 1000;
    
    private final String accountNumber;
    private final String accountHolder;
    private final String accountType;
    private double balance;
    private final List<Transaction> transactionHistory;
    private final LocalDateTime createdDate;
    private boolean isActive;
    
    // Constructor
    public Account(String accountHolder, String accountType, double initialDeposit) {
        this.accountNumber = generateAccountNumber();
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.balance = initialDeposit;
        this.transactionHistory = new ArrayList<>();
        this.createdDate = LocalDateTime.now();
        this.isActive = true;
        
        // Record initial deposit
        if (initialDeposit > 0) {
            addTransaction("INITIAL_DEPOSIT", initialDeposit, "Account opened with initial deposit");
        }
    }

    public static String repeat(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
    
    // Generate unique account number
    private static String generateAccountNumber() {
        return "ACC" + (accountCounter++);
    }
    
    // Deposit money into account
    public boolean deposit(double amount) {
        if (!isActive) {
            System.out.println(" Account is inactive. Cannot perform deposit.");
            return false;
        }
        
        if (amount <= 0) {
            System.out.println(" Invalid amount. Deposit must be positive.");
            return false;
        }
        
        balance += amount;
        addTransaction("DEPOSIT", amount, "Cash deposit");
        System.out.println(" Deposit successful! Amount: " + amount);
        return true;
    }
    
    // Withdraw money from account
    public boolean withdraw(double amount) {
        if (!isActive) {
            System.out.println(" Account is inactive. Cannot perform withdrawal.");
            return false;
        }
        
        if (amount <= 0) {
            System.out.println(" Invalid amount. Withdrawal must be positive.");
            return false;
        }
        
        if (amount > balance) {
            System.out.println(" Insufficient balance! Available: " + balance);
            return false;
        }
        
        balance -= amount;
        addTransaction("WITHDRAWAL", amount, "Cash withdrawal");
        System.out.println(" Withdrawal successful! Amount: " + amount);
        return true;
    }
    
    // Transfer money to another account
    public boolean transfer(Account recipient, double amount) {
        if (!isActive) {
            System.out.println(" Account is inactive. Cannot perform transfer.");
            return false;
        }
        
        if (recipient == null || !recipient.isActive) {
            System.out.println(" Invalid or inactive recipient account.");
            return false;
        }
        
        if (amount <= 0) {
            System.out.println(" Invalid amount. Transfer must be positive.");
            return false;
        }
        
        if (amount > balance) {
            System.out.println(" Insufficient balance for transfer!");
            return false;
        }
        
        balance -= amount;
        recipient.balance += amount;
        
        addTransaction("TRANSFER_OUT", amount, "Transfer to " + recipient.accountNumber);
        recipient.addTransaction("TRANSFER_IN", amount, "Transfer from " + this.accountNumber);
        
        System.out.println(" Transfer successful! Amount: " + amount + " to " + recipient.accountNumber);
        return true;
    }
    
    // Add transaction to history
    private void addTransaction(String type, double amount, String description) {
        Transaction txn = new Transaction(type, amount, description, balance);
        transactionHistory.add(txn);
    }
    
    // Display account details
    public void displayAccountInfo() {
        System.out.println("\n" + repeat("=", 60));
        System.out.println(repeat(" ", 10)+"ACCOUNT INFORMATION");
        System.out.println(repeat("=", 60));
        System.out.println("Account Number    : " + accountNumber);
        System.out.println("Account Holder    : " + accountHolder);
        System.out.println("Account Type      : " + accountType);
        System.out.println("Current Balance   : " + balance);
        System.out.println("Account Status    : " + (isActive ? "Active " : "Inactive "));
        System.out.println("Created Date      : " + createdDate.format(DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm")));
        System.out.println(repeat("=", 60));
    }
    
    // Display transaction history
    public void displayTransactionHistory() {
        System.out.println("\n" + repeat("=", 90));
        System.out.println("TRANSACTION HISTORY - " + accountNumber);
        System.out.println(repeat("=", 90));
        
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            System.out.printf("%-20s %-18s %-12s %-25s %-12s%n", 
                "Date & Time", "Type", "Amount", "Description", "Balance");
            System.out.println(repeat("-", 90));
            
            for (Transaction txn : transactionHistory) {
                System.out.println(txn);
            }
        }
        System.out.println(repeat("=", 90));
    }
    
    // Display last N transactions
    public void displayRecentTransactions(int count) {
        System.out.println("\n" + repeat("=", 90));
        System.out.println("RECENT TRANSACTIONS (Last " + count + ")");
        System.out.println(repeat("=", 90));
        
        int start = Math.max(0, transactionHistory.size() - count);
        List<Transaction> recent = transactionHistory.subList(start, transactionHistory.size());
        
        if (recent.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            System.out.printf("%-20s %-18s %-12s %-25s %-12s%n", 
                "Date & Time", "Type", "Amount", "Description", "Balance");
            System.out.println(repeat("-", 90));
            
            for (Transaction txn : recent) {
                System.out.println(txn);
            }
        }
        System.out.println(repeat("=", 90));
    }
    
    // Check balance
    public double getBalance() {
        return balance;
    }
    
    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getAccountHolder() {
        return accountHolder;
    }
    
    public String getAccountType() {
        return accountType;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    // Close account
    public void closeAccount() {
        if (balance > 0) {
            System.out.println(" Cannot close account with remaining balance. Please withdraw all funds first.");
            return;
        }
        isActive = false;
        addTransaction("ACCOUNT_CLOSED", 0, "Account closed by user");
        System.out.println(" Account closed successfully.");
    }
    
    // Inner class for Transaction
    private static class Transaction {
        private final LocalDateTime timestamp;
        private final String type;
        private final double amount;
        private final String description;
        private final double balanceAfter;
        
        public Transaction(String type, double amount, String description, double balanceAfter) {
            this.timestamp = LocalDateTime.now();
            this.type = type;
            this.amount = amount;
            this.description = description;
            this.balanceAfter = balanceAfter;
        }
        
        @Override
        public String toString() {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yy HH:mm:ss");
            return String.format("%-20s %-18s %-11.2f %-25s %-11.2f",
                timestamp.format(formatter), type, amount, description, balanceAfter);
        }
    }
}