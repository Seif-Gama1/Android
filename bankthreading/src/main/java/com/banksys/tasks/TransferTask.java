package com.banksys.tasks;

import com.banksys.Bank;

public class TransferTask extends Thread {
    private final Bank bank;
    private final String sender;
    private final String receiver;
    private final double amount;

    public TransferTask(Bank bank, String sender, String receiver, double amount) {
        this.bank = bank;
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
    }

    @Override
    public void run() {
        boolean success = bank.transfer(sender, receiver, amount);

        if (success) {
            System.out.println(
                    "[Transfer Thread] Successfully transferred "
                    + amount + " from " + sender + " to " + receiver);
        }else{
            System.out.println("[Transfer Thread] Transfer failed.");
        }
    }
}