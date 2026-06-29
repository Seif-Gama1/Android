package com.banksys.tasks;

import com.banksys.Bank;
public class WithdrawTask extends Thread {
    private final Bank bank;
    private final String accountNumber;
    private final double amount;
    public WithdrawTask(Bank bank, String accountNumber, double amount) {
        this.bank = bank;
        this.accountNumber = accountNumber;
        this.amount = amount;
    }

    @Override
    public void run() {
        boolean success = bank.withdraw(accountNumber, amount);
        if (success){
            System.out.println( "[Withdraw Thread] Successfully withdrew " +
                    amount + " from account " + accountNumber);
        }else{
            System.out.println("[Withdraw Thread] Withdrawal failed.");
        }
    }
}