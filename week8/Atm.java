package week8;


/**
 * Write a description of class ba here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// Atm.java - Separate class to test bank operations
public class Atm {
    public static void main(String[] args) {
        // Create a BankAccount object
        BankAccount account = new BankAccount("ACC1001", 5000.0, "John Doe");
        
        System.out.println("=== Bank Account System ===");
        System.out.println("Account Holder: " + account.getName());
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Initial Balance: $" + account.getBalance());
        System.out.println();
        
        // Test deposit operation
        System.out.println("--- Deposit Operation ---");
        account.deposit(2000.0);
        System.out.println("Current Balance: $" + account.getBalance());
        System.out.println();
        
        // Test successful withdrawal
        System.out.println("--- Withdrawal Operation (Successful) ---");
        boolean result1 = account.withdraw(1500.0);
        System.out.println("Withdrawal Status: " + (result1 ? "Success" : "Failed"));
        System.out.println("Current Balance: $" + account.getBalance());
        System.out.println();
        
        // Test failed withdrawal (insufficient balance)
        System.out.println("--- Withdrawal Operation (Failed - Insufficient Balance) ---");
        boolean result2 = account.withdraw(10000.0);
        System.out.println("Withdrawal Status: " + (result2 ? "Success" : "Failed"));
        System.out.println("Current Balance: $" + account.getBalance());
        System.out.println();
        
        // Test invalid deposit
        System.out.println("--- Invalid Deposit Operation ---");
        account.deposit(-500.0);
        System.out.println("Current Balance: $" + account.getBalance());
        System.out.println();
        
        // Final balance
        System.out.println("=== Final Account Summary ===");
        System.out.println("Account Holder: " + account.getName());
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Final Balance: $" + account.getBalance());
    }
}