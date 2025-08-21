package org.example;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

class ConcurrentBank {
    private final Map<Integer, BankAccount> accounts = new ConcurrentHashMap<>();
    private int nextAccountNumber = 1;

    public synchronized BankAccount createAccount(int initialBalance) {
        int accountNumber = nextAccountNumber++;
        BankAccount account = new BankAccount(accountNumber, initialBalance);
        accounts.put(accountNumber, account);
        return account;
    }

    public void transfer(BankAccount from, BankAccount to, int amount) {
        if (from == to) throw new IllegalArgumentException("Cannot transfer to the same account");

        BankAccount firstLock = from.getAccountNumber() < to.getAccountNumber() ? from : to;
        BankAccount secondLock = from.getAccountNumber() < to.getAccountNumber() ? to : from;

        synchronized (firstLock) {
            synchronized (secondLock) {
                from.withdraw(amount);
                to.deposit(amount);
                System.out.println(Thread.currentThread().getName() +
                        " transferred " + amount + " from #" + from.getAccountNumber() +
                        " to #" + to.getAccountNumber());
            }
        }
    }

    public int getTotalBalance() {
        int sum = 0;
        for (BankAccount account : accounts.values()) {
            synchronized (account) {
                sum += account.getBalance();
            }
        }
        return sum;
    }
}