package com.bankingsys.bank;

import java.util.HashMap;

public class Bank {

    private HashMap<String, Account> accounts = new HashMap<>();

    public boolean createAccount(String number, String owner) {

        if (accounts.containsKey(number))
            return false;

        accounts.put(number, new Account(number, owner));
        return true;
    }

    public boolean removeAccount(String number) {

        if (!accounts.containsKey(number))
            return false;

        accounts.remove(number);
        return true;
    }

    public boolean deposit(String number, double amount) {

        Account account = accounts.get(number);

        if (account == null)
            return false;

        return account.deposit(amount);
    }

    public boolean withdraw(String number, double amount) {

        Account account = accounts.get(number);

        if (account == null)
            return false;

        return account.withdraw(amount);
    }

    public Double checkBalance(String number) {

        Account account = accounts.get(number);

        if (account == null)
            return null;

        return account.getBalance();
    }

    public boolean transfer(String from, String to, double amount) {

        if (from.equals(to))
            return false;

        Account sender = accounts.get(from);
        Account receiver = accounts.get(to);

        if (sender == null || receiver == null)
            return false;

        if (!sender.withdraw(amount))
            return false;

        receiver.receive(amount);
        return true;
    }
}