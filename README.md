# 🏦 Bank Account Simulation System

A comprehensive Java-based banking system that simulates real-world banking operations with an elegant, user-friendly interface.

---

## 📋 Table of Contents
- [Features](#-features)
- [Project Structure](#-project-structure)
- [Create-project](#-folder--setup)
- [How to Run](#-how-to-run)
- [Usage Guide](#-usage-guide)
- [Technical Details](#-technical-details)
- [Screenshots](#-screenshots)
- [Future Enhancements](#-future-enhancements)
- [Developer](#-developer)
- [License](#-license)
- [Contributing](#-contributing)

---

## ✨ Features

### Core Banking Operations
- ✅ **Account Management:** Create and manage multiple bank accounts
- 💰 **Deposit:** Add funds to any account with validation
- 💸 **Withdrawal:** Withdraw funds with balance checking
- 🔄 **Transfer:** Transfer money between accounts seamlessly
- 📊 **Balance Inquiry:** Check account balance instantly
- 📜 **Transaction History:** Complete audit trail of all transactions
- 🔒 **Account Closure:** Close accounts with proper validation

### Advanced Features
- Multiple Account Types: Savings, Current, and Fixed Deposit accounts
- Unique Account Numbers: Auto-generated account numbers (ACC1000, ACC1001...)
- Transaction Timestamps: Every transaction recorded with date and time
- Balance Tracking: View balance after each transaction
- Input Validation: Robust error handling for all operations
- Pretty Console Output: Professional formatting with emojis and borders
- Sample Data: Pre-loaded demo accounts for testing

---

## 📁 Project Structure

### BankAssessment/
 - │
 - ├── Account.java # Account class with all banking operations
 - ├── BankSystem.java # Main system with menu-driven interface
 - └── README.md # Project documentation

---

### Step 1: Create Project

1. Create a new folder: BankAccountSimulation
2. Open the folder in VS Code
3. Create two files:
   - Account.java
   - BankSystem.java

 ### 🚀 Step 2: How to Run

 ### Using Terminal/Command Prompt

```bash
 # Navigate to project directory
cd BankAccountSimulation

# Compile the Java files
javac Account.java BankSystem.java

# Run the program
java BankSystem
```
---

  ## 📖 Usage Guide
  - Sample Accounts
  - The system comes with two pre-loaded accounts for testing:
    - ACC1000 - Rahul Sharma (Savings, ₹50,000)
    - ACC1001 - Priya Patel (Current, ₹100,000)
  
  ---

## 🔨 Technical Details
### Object-Oriented Design

  1. Encapsulation: Private fields with public methods
  2. Data Abstraction: Inner Transaction class
  3. Code Reusability: Helper methods for common operations
  4. Single Responsibility: Each class has a clear purpose

---

 ## 📸 Screenshots

### Welcome Banner

```bash

======================================================================
║                                                                    ║
║               🏦 SECURE BANK MANAGEMENT SYSTEM 🏦                 ║
║                                                                    ║
║                    Your Trust, Our Commitment                      ║
║                                                                    ║
======================================================================

✅ Sample accounts created for demonstration:
   • ACC1000 - Rahul Sharma
   • ACC1001 - Priya Patel

```
### Main Menu

```bash
Main Menu
┌────────────────────────────────────────────────────────────────────┐
│                         MAIN MENU                                  │
├────────────────────────────────────────────────────────────────────┤
│  1. Create New Account                                             │
│  2. Deposit Money                                                  │
│  3. Withdraw Money                                                 │
│  4. Transfer Money                                                 │
│  5. Check Balance                                                  │
│  6. View Account Details                                           │
│  7. View Transaction History                                       │
│  8. List All Accounts                                              │
│  9. Close Account                                                  │
│  0. Exit                                                           │
└────────────────────────────────────────────────────────────────────┘

```

### Account Information Display

```bash

============================================================
📋 ACCOUNT INFORMATION
============================================================
Account Number    : ACC1000
Account Holder    : Rahul Sharma
Account Type      : Savings
Current Balance   : ₹50000.00
Account Status    : Active ✓
Created Date      : 29-Sep-2024 10:30
============================================================

```
### Transaction History

```bash

==========================================================================================
📜 TRANSACTION HISTORY - ACC1000
==========================================================================================
Date & Time          Type               Amount       Description               Balance      
------------------------------------------------------------------------------------------
29-Sep-24 10:30:15   INITIAL_DEPOSIT   ₹50000.00    Account opened            ₹50000.00   
29-Sep-24 11:15:22   DEPOSIT           ₹10000.00    Cash deposit              ₹60000.00   
29-Sep-24 14:20:33   WITHDRAWAL        ₹5000.00     Cash withdrawal           ₹55000.00   
29-Sep-24 15:45:10   TRANSFER_OUT      ₹2000.00     Transfer to ACC1001       ₹53000.00   
==========================================================================================

```

### All Accounts List

```bash

================================================================================
ALL BANK ACCOUNTS
================================================================================
Account No      Holder Name              Type              Balance        Status    
--------------------------------------------------------------------------------
ACC1000         Rahul Sharma             Savings           ₹50000.00      Active    
ACC1001         Priya Patel              Current           ₹100000.00     Active    
ACC1002         John Doe                 Fixed Deposit     ₹75000.00      Active    
================================================================================

```




---

## 👨‍💻 Developer
- **Name:** Ujjwal Singh
- **Contact :** ujjwalrajput1006@gmail.com
- **Project Type:** Java Console Application
- **Concepts Used:** OOP, Collections, Exception Handling, Date-Time API
- **Complexity:** Intermediate
- **Code Quality:** Production-ready with proper documentation

--- 

## 📝 License
This is an educational project created for learning purposes.

---

## 🤝 Contributing
Feel free to fork this project and add your own features!


