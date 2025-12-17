package com.rajeev.banking;

import java.util.HashMap;
import java.util.Map;

public class BankService {

    private Map<Integer, BankAccount> accounts = new HashMap<>();

    public void createSavingsAccount(int accNo, String name, double balance) {
        accounts.put(accNo, new SavingsAccount(accNo, name, balance));
        System.out.println("Savings account created successfully.");
    }

    public void createCurrentAccount(int accNo, String name, double balance) {
        accounts.put(accNo, new CurrentAccount(accNo, name, balance));
        System.out.println("Current account created successfully.");
    }

    public BankAccount getAccount(int accNo) {
        return accounts.get(accNo);
    }

    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        for (BankAccount acc : accounts.values()) {
            acc.display();
            System.out.println("--------------------");
        }
    }
}
