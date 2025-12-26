package week8;


/**
 * Write a description of class bank here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// BankAccount.java
class BankAccount {
    // Private attributes
    private String accountNumber;
    private double balance;
    private String name;
    
    // Constructor to initialize all fields
    public BankAccount(String accountNumber, double balance, String name) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.name = name;
    }
    
    // Getter method to return balance
    public double getBalance() {
        return balance;
    }
    
    // Getter methods for other attributes
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getName() {
        return name;
    }
    
    // Method to deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful! Amount deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount. Amount must be positive.");
        }
    }
    
    // Method to withdraw money
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount. Amount must be positive.");
            return false;
        }
        
        if (amount > balance) {
            System.out.println("Insufficient balance! Withdrawal failed.");
            return false;
        }
        
        balance -= amount;
        System.out.println("Withdrawal successful! Amount withdrawn: $" + amount);
        return true;
    }
}

