package com.banksys;

import com.banksys.model.Account;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Bank {
    private final Map<String, Account> accounts;

    public Bank() {
        accounts = new HashMap<>();
    }

    public synchronized boolean createAccount(String accountNumber, String ownerName) {
        if (accounts.containsKey(accountNumber)) {
            return false;
        }
        Account account = new Account(accountNumber, ownerName);
        accounts.put(accountNumber, account);

        return true;
    }

    public synchronized boolean addAccount(Account account) {
        if (accounts.containsKey(account.getAccountNumber())) {
            return false;
        }
        accounts.put(account.getAccountNumber(), account);

        return true;
    }

    public synchronized boolean removeAccount(String accountNumber) {
        return accounts.remove(accountNumber) != null;
    }

    public Account findAccount(String accountNumber) {

        return accounts.get(accountNumber);
    }

    public boolean deposit(String accountNumber, double amount) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            return false;
        }

        account.deposit(amount);

        return true;
    }

    public boolean withdraw(String accountNumber, double amount) {

        Account account = findAccount(accountNumber);

        if (account == null) {
            return false;
        }

        return account.withdraw(amount);
    }

    public boolean transfer(String senderNumber,
                            String receiverNumber,
                            double amount) {

        if (senderNumber.equals(receiverNumber)) {
            return false;
        }

        Account sender = findAccount(senderNumber);
        Account receiver = findAccount(receiverNumber);

        if (sender == null || receiver == null) {
            return false;
        }

        Account first =
                sender.getAccountNumber().compareTo(receiver.getAccountNumber()) < 0
                        ? sender
                        : receiver;

        Account second =
                first == sender
                        ? receiver
                        : sender;

        synchronized (first){
            synchronized (second){
                if (!sender.withdraw(amount)){
                    return false;
                }

                receiver.deposit(amount);

                return true;
            }
        }
    }

    public double getBalance(String accountNumber) {
        Account account = findAccount(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found.");
        }
        return account.getBalance();
    }

    public String getAccountInformation(String accountNumber) {
        Account account = findAccount(accountNumber);
        if (account == null) {
            return "Account not found.";
        }
        return account.toString();
    }

    public Collection<Account> getAllAccounts(){
        return accounts.values();
    }
}