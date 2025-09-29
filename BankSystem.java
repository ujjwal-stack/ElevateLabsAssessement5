import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

/**
 * Main Banking System - Manages multiple accounts and user interactions
 * Provides a menu-driven interface for banking operations
 */
public class BankSystem {
    private static Map<String, Account> accounts = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        displayWelcomeBanner();

        // Create sample accounts for demonstration
        createSampleAccounts();

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    createNewAccount();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    transferMoney();
                    break;
                case 5:
                    checkBalance();
                    break;
                case 6:
                    viewAccountDetails();
                    break;
                case 7:
                    viewTransactionHistory();
                    break;
                case 8:
                    listAllAccounts();
                    break;
                case 9:
                    closeAccount();
                    break;
                case 0:
                    running = false;
                    displayExitMessage();
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }

            if (running) {
                pauseExecution();
            }
        }

        scanner.close();
    }

    // Display welcome banner
    private static void displayWelcomeBanner() {
        System.out.println("\n" + Account.repeat("=", 70));
        System.out.println("║" + Account.repeat(" ", 68) + "║");
        System.out.println("║" + Account.repeat(" ", 18) + " SECURE BANK MANAGEMENT SYSTEM " + Account.repeat(" ", 19) + "║");
        System.out.println("║" + Account.repeat(" ", 68) + "║");
        System.out.println("║" + Account.repeat(" ", 21)  + "Your Trust, Our Commitment" + Account.repeat(" ", 21) + "║");
        System.out.println("║" + Account.repeat(" ", 68) + "║");
        System.out.println(Account.repeat("=", 70));
    }


    // Display main menu
    private static void displayMainMenu() {
        System.out.println("\n" + "┌" + Account.repeat("─", 68) + "┐");
        System.out.println("│" + Account.repeat(" ", 25) + "MAIN MENU" + Account.repeat(" ", 34) + "│");
        System.out.println("├" + Account.repeat("─", 68) + "┤");
        System.out.println("│  1. Create New Account" + Account.repeat(" ", 45) + "│");
        System.out.println("│  2. Deposit Money" + Account.repeat(" ", 50) + "│");
        System.out.println("│  3. Withdraw Money" + Account.repeat(" ", 49) + "│");
        System.out.println("│  4. Transfer Money" + Account.repeat(" ", 49) + "│");
        System.out.println("│  5. Check Balance" + Account.repeat(" ", 50) + "│");
        System.out.println("│  6. View Account Details" + Account.repeat(" ", 43) + "│");
        System.out.println("│  7. View Transaction History" + Account.repeat(" ", 39) + "│");
        System.out.println("│  8. List All Accounts" + Account.repeat(" ", 46) + "│");
        System.out.println("│  9. Close Account" + Account.repeat(" ", 50) + "│");
        System.out.println("│  0. Exit" + Account.repeat(" ", 59) + "│");
        System.out.println("└" + Account.repeat("─", 68) + "┘");
    }

    // Create sample accounts
    private static void createSampleAccounts() {
        Account acc1 = new Account("Rahul Sharma", "Savings", 50000);
        Account acc2 = new Account("Priya Patel", "Current", 100000);

        accounts.put(acc1.getAccountNumber(), acc1);
        accounts.put(acc2.getAccountNumber(), acc2);

        System.out.println("\n Sample accounts created for demonstration:");
        System.out.println("  1. " + acc1.getAccountNumber() + " - " + acc1.getAccountHolder());
        System.out.println("  2. " + acc2.getAccountNumber() + " - " + acc2.getAccountHolder());
    }

    // Create new account
    private static void createNewAccount() {
        System.out.println("\n" + Account.repeat("=", 60));
        System.out.println("CREATE NEW ACCOUNT");
        System.out.println(Account.repeat("=", 60));

        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();

        System.out.println("\nSelect Account Type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.println("3. Fixed Deposit Account");
        int typeChoice = getIntInput("Enter choice (1-3): ");

        String accountType;
        switch (typeChoice) {
            case 1:
                accountType = "Savings";
                break;
            case 2:
                accountType = "Current";
                break;
            case 3:
                accountType = "Fixed Deposit";
                break;
            default:
                System.out.println("Invalid choice. Defaulting to Savings.");
                accountType = "Savings";
        }

        double initialDeposit = getDoubleInput("Enter Initial Deposit Amount (min 1000): ");

        if (initialDeposit < 1000) {
            System.out.println("Minimum initial deposit is 1000. Account creation failed.");
            return;
        }

        Account newAccount = new Account(name, accountType, initialDeposit);
        accounts.put(newAccount.getAccountNumber(), newAccount);

        System.out.println("\n Account created successfully!");
        newAccount.displayAccountInfo();
    }

    // Deposit money
    private static void depositMoney() {
        System.out.println("\n" + Account.repeat("=", 60));
        System.out.println("DEPOSIT MONEY");
        System.out.println(Account.repeat("=", 60));

        String accNum = getAccountNumber();
        Account account = accounts.get(accNum);

        if (account == null) {
            System.out.println(" Account not found!");
            return;
        }

        double amount = getDoubleInput("Enter deposit amount: ");
        account.deposit(amount);
        System.out.println("Current Balance: " + account.getBalance());
    }

    // Withdraw money
    private static void withdrawMoney() {
        System.out.println("\n" + Account.repeat("=", 60));
        System.out.println("WITHDRAW MONEY");
        System.out.println(Account.repeat("=", 60));

        String accNum = getAccountNumber();
        Account account = accounts.get(accNum);

        if (account == null) {
            System.out.println(" Account not found!");
            return;
        }

        double amount = getDoubleInput("Enter withdrawal amount: ");
        account.withdraw(amount);
        System.out.println("Current Balance: " + account.getBalance());
    }

    // Transfer money
    private static void transferMoney() {
        System.out.println("\n" + Account.repeat("=", 60));
        System.out.println("TRANSFER MONEY");
        System.out.println(Account.repeat("=", 60));

        System.out.print("Enter Source Account Number: ");
        String sourceAccNum = scanner.nextLine();
        Account sourceAccount = accounts.get(sourceAccNum);

        if (sourceAccount == null) {
            System.out.println(" Source account not found!");
            return;
        }

        System.out.print("Enter Destination Account Number: ");
        String destAccNum = scanner.nextLine();
        Account destAccount = accounts.get(destAccNum);

        if (destAccount == null) {
            System.out.println(" Destination account not found!");
            return;
        }

        double amount = getDoubleInput("Enter transfer amount: ");
        sourceAccount.transfer(destAccount, amount);
    }

    // Check balance
    private static void checkBalance() {
        System.out.println("\n" + Account.repeat("=", 60));
        System.out.println("CHECK BALANCE");
        System.out.println(Account.repeat("=", 60));

        String accNum = getAccountNumber();
        Account account = accounts.get(accNum);

        if (account == null) {
            System.out.println(" Account not found!");
            return;
        }

        System.out.println("\nAccount: " + accNum);
        System.out.println("   Holder: " + account.getAccountHolder());
        System.out.println("   Current Balance: " + String.format("%.2f", account.getBalance()));
    }

    // View account details
    private static void viewAccountDetails() {
        String accNum = getAccountNumber();
        Account account = accounts.get(accNum);

        if (account == null) {
            System.out.println(" Account not found!");
            return;
        }

        account.displayAccountInfo();
    }

    // View transaction history
    private static void viewTransactionHistory() {
        String accNum = getAccountNumber();
        Account account = accounts.get(accNum);

        if (account == null) {
            System.out.println(" Account not found!");
            return;
        }

        System.out.println("\n1. View All Transactions");
        System.out.println("2. View Recent Transactions");
        int choice = getIntInput("Enter choice: ");

        if (choice == 1) {
            account.displayTransactionHistory();
        } else if (choice == 2) {
            int count = getIntInput("Enter number of recent transactions to view: ");
            account.displayRecentTransactions(count);
        } else {
            System.out.println("Invalid choice!");
        }
    }

    // List all accounts
    private static void listAllAccounts() {
        System.out.println("\n" + Account.repeat("=", 80));
        System.out.println("ALL BANK ACCOUNTS");
        System.out.println(Account.repeat("=", 80));

        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        System.out.printf("%-15s %-25s %-18s %-15s %-10s%n",
                "Account No", "Holder Name", "Type", "Balance", "Status");
        System.out.println(Account.repeat("-", 80));

        for (Account acc : accounts.values()) {
            System.out.printf("%-15s %-25s %-18s %-14.2f %-10s%n",
                    acc.getAccountNumber(),
                    acc.getAccountHolder(),
                    acc.getAccountType(),
                    acc.getBalance(),
                    acc.isActive() ? "Active" : "Inactive");
        }
        System.out.println(Account.repeat("=", 80));
    }

    // Close account
    private static void closeAccount() {
        System.out.println("\n" + Account.repeat("=", 60));
        System.out.println("CLOSE ACCOUNT");
        System.out.println(Account.repeat("=", 60));

        String accNum = getAccountNumber();
        Account account = accounts.get(accNum);

        if (account == null) {
            System.out.println(" Account not found!");
            return;
        }

        System.out.print("Are you sure you want to close this account? (yes/no): ");
        String confirm = scanner.nextLine().toLowerCase();

        if (confirm.equals("yes")) {
            account.closeAccount();
        } else {
            System.out.println("Account closure cancelled.");
        }
    }

    // Helper method to get account number
    private static String getAccountNumber() {
        System.out.print("Enter Account Number: ");
        return scanner.nextLine();
    }

    // Helper method to get integer input
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input! Please enter a number.");
            }
        }
    }

    // Helper method to get double input
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input! Please enter a valid amount.");
            }
        }
    }

    // Pause execution
    private static void pauseExecution() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }

    // Display exit message

    private static void displayExitMessage() {
        System.out.println("\n" + Account.repeat("═", 70));
        System.out.println("║" + Account.repeat(" ", 68) + "║");
        System.out.println("║" + Account.repeat(" ", 15) + "Thank you for using Secure Bank!" + Account.repeat(" ", 21) + "║");
        System.out.println("║" + Account.repeat(" ", 20) + "Have a great day! " + Account.repeat(" ", 30) + "║");
        System.out.println("║" + Account.repeat(" ", 68) + "║");
        System.out.println(Account.repeat("═", 70));
    }
}