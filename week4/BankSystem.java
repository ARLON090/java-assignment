package week4;
import java.util.Scanner;

class BankAccount {
    private long accountNumber;
    private double balance;

    BankAccount(long aN, double b) {
        this.accountNumber = aN;
        this.balance = b;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Amount deposited: " + amount);
        System.out.println("Current balance: " + balance);
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Amount withdrawn: " + amount);
            System.out.println("Current balance: " + balance);
        }
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }
}

class SavingAccount extends BankAccount {
    private double interestRate;

    SavingAccount(double interestRate, long aN, double b) {
        super(aN, b);
        this.interestRate = interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    void addInterest() {
        double time = 4;
        double interest = getBalance() * (interestRate / 100) * time;

        setBalance(getBalance() + interest);

        System.out.println("\nInterest added: " + interest);
        System.out.println("Balance after interest: " + getBalance());
    }

    void display() {
        System.out.println("\nAccount Details");
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("Current Balance: " + getBalance());
        System.out.println("Interest Rate: " + getInterestRate() + "%");
    }
}

public class BankSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SavingAccount s1 = new SavingAccount(3.5, 0, 6700);

        System.out.print("Enter account number: ");
        long accountNumber = sc.nextLong();
        s1.setAccountNumber(accountNumber);

        s1.display();

        System.out.print("\nEnter amount to deposit: ");
        double depositAmount = sc.nextDouble();
        s1.deposit(depositAmount);

        System.out.print("\nEnter amount to withdraw: ");
        double withdrawAmount = sc.nextDouble();
        s1.withdraw(withdrawAmount);

        s1.display();

        s1.addInterest();

        sc.close();
    }
}