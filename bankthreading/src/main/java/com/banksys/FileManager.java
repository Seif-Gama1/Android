package com.banksys;

import com.banksys.model.Account;

import java.io.*;
import java.util.Scanner;

public class FileManager {
    private final String fileName;
    public FileManager(String fileName){
        this.fileName = fileName;
    }

    public void saveAccounts(Bank bank){
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (Account account : bank.getAllAccounts()) {
                writer.println(account.serialize());
            }
        } catch (IOException e){
            System.out.println("Failed to save accounts.");
            e.printStackTrace();
        }
    }

    public void loadAccounts(Bank bank){
        File file = new File(fileName);
        if (!file.exists()){
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.isBlank()){
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length != 3){
                    continue;
                }

                String accountNumber = parts[0];
                String ownerName = parts[1];
                double balance = Double.parseDouble(parts[2]);

                Account account = new Account(accountNumber, ownerName, balance);
                bank.addAccount(account);
            }
        }catch (IOException e){
            System.out.println("Failed to load accounts.");
            e.printStackTrace();
        }catch (NumberFormatException e){
            System.out.println("Corrupted account file.");
            e.printStackTrace();
        }
    }
}