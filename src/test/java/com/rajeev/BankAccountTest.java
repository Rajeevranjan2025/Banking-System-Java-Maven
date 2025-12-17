package com.rajeev.banking;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BankAccountTest {

    @Test
    void testSavingsAccountDeposit() {
        BankAccount account = new SavingsAccount(101, "Rajeev", 1000);
        account.deposit(500);
        assertEquals(1500, account.balance);
    }

    @Test
    void testSavingsAccountWithdraw() {
        BankAccount account = new SavingsAccount(102, "Rajeev", 2000);
        account.withdraw(1000);
        assertEquals(1000, account.balance);
    }

    @Test
    void testInvalidDeposit() {
        BankAccount account = new SavingsAccount(103, "Rajeev", 1000);
        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> account.deposit(-500)
        );
        assertEquals("Invalid deposit amount", exception.getMessage());
    }
}
