import java.util.*;

class Account {
    private int accNo;
    private String name;
    private int balance;

    public Account(int accNo, String name, int balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    public int getAccNo() {
        return accNo;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public void withdraw(int amount) {
        if (amount > balance) {
            System.out.println("Insufficient fund");
        } else {
            balance -= amount;
            System.out.println("Balance: " + balance);
        }
    }

    public void deposit(int amount) {
        balance += amount;
        System.out.println("Balance: " + balance);
    }
}

public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Account[] accounts = {
            new Account(1, "Sunitha", 5000),
            new Account(2, "Vineetha", 7000),
            new Account(3, "Mamitha", 11000)
        };

        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();

        Account current = null;

        for (Account a : accounts) {
            if (a.getAccNo() == accNo) {
                current = a;
                break;
            }
        }

        if (current == null) {
            System.out.println("No such account");
            return;
        }

        System.out.println("Hi " + current.getName());
        System.out.println("1 Withdraw");
        System.out.println("2 Check Balance");
        System.out.println("3 Deposit");

        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter amount: ");
            current.withdraw(sc.nextInt());
        } 
        else if (choice == 2) {
            System.out.println("Balance: " + current.getBalance());
        } 
        else if (choice == 3) {
            System.out.print("Enter amount: ");
            current.deposit(sc.nextInt());
        }
    }
}