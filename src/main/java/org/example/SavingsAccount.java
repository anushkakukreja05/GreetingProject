package org.example;

public class SavingsAccount {
    double balance;
    String accHolderName;

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if(amount > balance) {
            System.out.println("Insufficient balance");
        }
        else {
            balance -= amount;
//            balance -= 2;
        }
    }

    public double getBalance() {
        System.out.println("Your balance : "  + balance);
        return balance;
    }
}
