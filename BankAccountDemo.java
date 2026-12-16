import java.util.Scanner;

interface BankAccount {
    void deposit(double amount);
    void withdraw(double amount);
    void displayBalance();
}

class SavingsAccount implements BankAccount {
    private double balance;

    SavingsAccount(double openingBalance) {
        balance = openingBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited into Savings Account.");
        } else {
            System.out.println("Enter a valid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Enter a valid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful from Savings Account.");
        }
    }

    public void displayBalance() {
        System.out.printf("Savings Account Balance: %.2f%n", balance);
    }
}

class CurrentAccount implements BankAccount {
    private double balance;
    private final double overdraftLimit = 5000.0;

    CurrentAccount(double openingBalance) {
        balance = openingBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited into Current Account.");
        } else {
            System.out.println("Enter a valid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Enter a valid withdrawal amount.");
        } else if (amount > balance + overdraftLimit) {
            System.out.println("Overdraft limit exceeded.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful from Current Account.");
        }
    }

    public void displayBalance() {
        System.out.printf("Current Account Balance: %.2f%n", balance);
    }
}

public class BankAccountDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter opening balance for Savings Account: ");
        BankAccount savings = new SavingsAccount(sc.nextDouble());

        System.out.print("Enter opening balance for Current Account: ");
        BankAccount current = new CurrentAccount(sc.nextDouble());

        System.out.print("Enter amount to deposit in Savings Account: ");
        savings.deposit(sc.nextDouble());

        System.out.print("Enter amount to withdraw from Savings Account: ");
        savings.withdraw(sc.nextDouble());

        System.out.print("Enter amount to deposit in Current Account: ");
        current.deposit(sc.nextDouble());

        System.out.print("Enter amount to withdraw from Current Account: ");
        current.withdraw(sc.nextDouble());

        savings.displayBalance();
        current.displayBalance();

        sc.close();
    }
}
