package com.rajeev.banking;

public class CurrentAccount extends BankAccount {

    private static final double OVERDRAFT_LIMIT = 10000;

    public CurrentAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance + OVERDRAFT_LIMIT) {
            throw new IllegalArgumentException("Overdraft limit exceeded");
        }
        balance -= amount;
    }

    @Override
    public void calculateInterest() {
        System.out.println("No interest for current account");
    }
}
