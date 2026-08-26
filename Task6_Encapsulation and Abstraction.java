// Task 6: Encapsulation and Abstraction

// Encapsulation
class BankAccount {

    private String accountNumber;
    private String accountHolderName;
    private double balance;

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    // Setters
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}

// Abstraction
abstract class Account {

    // Abstract method
    abstract void displayAccountType();

    // Normal method
    void welcomeMessage() {
        System.out.println("Welcome to the Banking System");
    }
}

// Child class
class SavingsAccount extends Account {

    // Implementing abstract method
    @Override
    void displayAccountType() {
        System.out.println("Account Type: Savings Account");
    }
}

// Main class
public class BankingSystem {

    public static void main(String[] args) {

        // Encapsulation
        BankAccount account = new BankAccount();

        account.setAccountNumber("ACC1001");
        account.setAccountHolderName("Sujisree");
        account.setBalance(25000);

        System.out.println("Bank Account Details:");
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Holder: " + account.getAccountHolderName());
        System.out.println("Balance: Rs." + account.getBalance());

        // Abstraction
        System.out.println("\nAbstraction:");

        SavingsAccount savings = new SavingsAccount();

        savings.welcomeMessage();
        savings.displayAccountType();
    }
}