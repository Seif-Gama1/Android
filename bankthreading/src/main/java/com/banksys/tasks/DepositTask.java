package com.banksys.tasks;

import com.banksys.Bank;

public class DepositTask extends Thread {
    private final Bank bank;
    private final String accountNumber;
    private final double amount;
    public DepositTask(Bank bank, String accountNumber, double amount){
        this.bank = bank;
        this.accountNumber = accountNumber;
        this.amount = amount;
    }

    @Override
    public void run(){
        boolean success = bank.deposit(accountNumber, amount);
        if (success){
            System.out.println( "[Deposit Thread] Successfully deposited " + 
                    amount + " into account " + accountNumber);
        }else{
            System.out.println("[Deposit Thread] Deposit failed.");
        }
    }
}