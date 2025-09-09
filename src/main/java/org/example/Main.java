package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
    SavingsAccount acc1 = new SavingsAccount();
    acc1.deposit(2000);
    acc1.getBalance();
    acc1.withdraw(500);
    acc1.getBalance();

    }
}
