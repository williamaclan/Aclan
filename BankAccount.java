
import java.util.Scanner;

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

public class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0.");
        }
        balance += amount;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0.");
        }

        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient Funds!");
        }

        balance -= amount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount("ACC-1001", "William Aclan", 500.00);

        try {
            System.out.println("=== BANK ACCOUNT EXCEPTION GATEKEEPER ===");
            System.out.println("Account: " + account.getAccountNumber());
            System.out.println("Holder: " + account.getAccountHolder());
            System.out.printf("Balance: PHP %.2f%n", account.getBalance());

            System.out.print("Enter withdrawal amount: ");
            account.withdraw(sc.nextDouble());

            System.out.print("Enter deposit amount: ");
            account.deposit(sc.nextDouble());

            System.out.println("Transaction Successful!");

        } catch (InsufficientFundsException e) {
            System.out.println("[EXCEPTION CAUGHT]: " + e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println("[INVALID AMOUNT]: " + e.getMessage());

        } catch (java.util.InputMismatchException e) {
            System.out.println("[INPUT ERROR]: Invalid input.");

        } finally {
            System.out.println("[SESSION COMPLETE]");
            System.out.printf("Current Balance: PHP %.2f%n", account.getBalance());
            System.out.println("Transaction log updated.");
            sc.close();
        }
    }
}
