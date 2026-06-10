import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Bank Account System!");
        System.out.print("Enter account owner name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter initial balance (GH₵): ");
        double initialBalance = Double.parseDouble(scanner.nextLine().trim());

        BankAccount account = new BankAccount(name, initialBalance);
        System.out.println("\n✅ Account created for " + name + "!");

        while (true) {
            System.out.println("\n" + "=".repeat(40));
            System.out.println("       🏦 BANK ACCOUNT SYSTEM");
            System.out.println("=".repeat(40));
            System.out.println("  1. Check Balance");
            System.out.println("  2. Deposit Money");
            System.out.println("  3. Withdraw Money");
            System.out.println("  4. View Transaction History");
            System.out.println("  5. Exit");
            System.out.println("=".repeat(40));
            System.out.print("\nEnter your choice (1-5): ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                System.out.println("\n💰 Current Balance: GH₵ " + account.getBalance());
                System.out.println("   Account Owner  : " + account.getOwnerName());

            } else if (choice.equals("2")) {
                System.out.print("Enter amount to deposit (GH₵): ");
                try {
                    double amount = Double.parseDouble(scanner.nextLine().trim());
                    account.deposit(amount);
                } catch (NumberFormatException e) {
                    System.out.println("❌ Invalid amount. Please enter a number.");
                }

            } else if (choice.equals("3")) {
                System.out.print("Enter amount to withdraw (GH₵): ");
                try {
                    double amount = Double.parseDouble(scanner.nextLine().trim());
                    account.withdraw(amount);
                } catch (NumberFormatException e) {
                    System.out.println("❌ Invalid amount. Please enter a number.");
                }

            } else if (choice.equals("4")) {
                account.printTransactionHistory();

            } else if (choice.equals("5")) {
                System.out.println("\nThank you for banking with us. Goodbye! 🏦\n");
                break;

            } else {
                System.out.println("\n⚠️  Invalid choice. Please enter 1 to 5.");
            }
        }
        scanner.close();
    }
}