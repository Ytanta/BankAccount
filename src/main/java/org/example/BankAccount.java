package org.example;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

class BankAccount {
    private final int accountNumber;
    private int balance;

    public BankAccount(int accountNumber, int initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public synchronized void deposit(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive");
        balance += amount;
    }

    public synchronized void withdraw(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Withdraw must be positive");
        if (balance < amount) throw new IllegalArgumentException("Not enough funds");
        balance -= amount;
    }

    public synchronized int getBalance() {
        return balance;
    }
}