package com.banksys.tasks;

import com.banksys.Bank;
import com.banksys.FileManager;

public class SaveTask extends Thread {
    private final FileManager fileManager;
    private final Bank bank;
    public SaveTask(FileManager fileManager, Bank bank) {
        this.fileManager = fileManager;
        this.bank = bank;
    }

    @Override
    public void run() {
        fileManager.saveAccounts(bank);
        System.out.println("[Save Thread] Accounts saved.");
    }
}