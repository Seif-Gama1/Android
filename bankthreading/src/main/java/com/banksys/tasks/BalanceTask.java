package com.banksys.tasks;

import com.banksys.Bank;
public class BalanceTask extends Thread {
    private final Bank bank;
    private final String accountNumber;
    public BalanceTask(Bank bank, String accountNumber) {
        this.bank = bank;
        this.accountNumber = accountNumber;
    }

    @Override
    public void run() {
        try{
            double balance = bank.getBalance(accountNumber);
            System.out.println("[Balance Thread] Current Balance = " + balance);
        }catch (IllegalArgumentException e) {
            System.out.println("[Balance Thread] " + e.getMessage());
        }
    }
}