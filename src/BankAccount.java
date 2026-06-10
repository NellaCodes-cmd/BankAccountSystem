import java.util.ArrayList;

public class BankAccount {
    private String ownerName;
    private double balance;
    private ArrayList<String> transactions;

    // Constructor - runs when you create a new account
    public BankAccount(String ownerName, double initialBalance) {
        this.ownerName = ownerName;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
        transactions.add("Account created with balance: GH₵ " + initialBalance);
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Deposit amount must be greater than zero.");
            return;
        }
        balance += amount;
        transactions.add("Deposited: GH₵ " + amount + " | New Balance: GH₵ " + balance);
        System.out.println("✅ GH₵ " + amount + " deposited successfully!");
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Withdrawal amount must be greater than zero.");
            return;
        }
        if (amount > balance) {
            System.out.println("❌ Insufficient funds! Your balance is GH₵ " + balance);
            return;
        }
        balance -= amount;
        transactions.add("Withdrew: GH₵ " + amount + " | New Balance: GH₵ " + balance);
        System.out.println("✅ GH₵ " + amount + " withdrawn successfully!");
    }

    // Check balance
    public double getBalance() {
        return balance;
    }

    // Get owner name
    public String getOwnerName() {
        return ownerName;
    }

    // Print all transactions
    public void printTransactionHistory() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        System.out.println("\n===== TRANSACTION HISTORY =====");
        for (int i = 0; i < transactions.size(); i++) {
            System.out.println((i + 1) + ". " + transactions.get(i));
        }
        System.out.println("================================");
    }
}
