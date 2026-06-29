package com.banksys;

import com.banksys.tasks.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)
        throws InterruptedException{
            Scanner scanner = new Scanner(System.in);
            Bank bank = new Bank();
            FileManager fileManager = new FileManager("accounts.txt");

            fileManager.loadAccounts(bank);
            boolean running = true;
            while (running) {
                System.out.println();
                System.out.println("====== BANK MENU ======");
                System.out.println("1. Create Account");
                System.out.println("2. Remove Account");
                System.out.println("3. Deposit");
                System.out.println("4. Withdraw");
                System.out.println("5. Transfer");
                System.out.println("6. Check Balance");
                System.out.println("7. View Account Information");
                System.out.println("8. Demonstrate Concurrent Transactions");
                System.out.println("9. Exit");
                System.out.print("Choice: ");

                int choice = scanner.nextInt();
                switch (choice) {
                    case 1 -> {
                        System.out.print("Account Number: ");
                        String number = scanner.next();
                        System.out.print("Owner Name: ");
                        String owner = scanner.next();

                        if (bank.createAccount(number, owner)) {
                            System.out.println("Account created.");
                            new SaveTask(fileManager, bank).start();
                        } else {
                            System.out.println("Account already exists.");
                        }
                    }
                    case 2 -> {
                        System.out.print("Account Number: ");
                        String number = scanner.next();
                        if (bank.removeAccount(number)) {
                            System.out.println("Account removed.");
                            new SaveTask(fileManager, bank).start();
                        }else{
                            System.out.println("Account not found.");
                        }
                    }
                    case 3 -> {
                        System.out.print("Account Number: ");
                        String number = scanner.next();
                        System.out.print("Amount: ");
                        double amount = scanner.nextDouble();

                        Thread t = new DepositTask(bank, number, amount);
                        t.start();
                        t.join();

                        new SaveTask(fileManager, bank).start();
                    }
                    case 4 -> {
                        System.out.print("Account Number: ");
                        String number = scanner.next();
                        System.out.print("Amount: ");
                        double amount = scanner.nextDouble();

                        Thread t = new WithdrawTask(bank, number, amount);
                        t.start();
                        t.join();
                        new SaveTask(fileManager, bank).start();
                    }
                    case 5 -> {
                        System.out.print("Sender: ");
                        String sender = scanner.next();
                        System.out.print("Receiver: ");
                        String receiver = scanner.next();
                        System.out.print("Amount: ");
                        double amount = scanner.nextDouble();

                        Thread t = new TransferTask(bank, sender, receiver, amount);
                        t.start();
                        t.join();
                        new SaveTask(fileManager, bank).start();
                    }
                    case 6 -> {
                        System.out.print("Account Number: ");
                        String number = scanner.next();

                        Thread t = new BalanceTask( bank, number);
                        t.start();
                        t.join();
                    }
                    case 7 -> {
                        System.out.print("Account Number: ");
                        String number = scanner.next();
                        System.out.println(bank.getAccountInformation(number));
                    }
                    case 8 -> {
                        System.out.print("Account Number: ");
                        String number = scanner.next();

                        Thread deposit1 = new DepositTask(bank, number, 500);
                        Thread withdraw1 = new WithdrawTask(bank, number, 200);
                        Thread deposit2 = new DepositTask(bank, number, 1000);
                        Thread withdraw2 = new WithdrawTask(bank, number, 300);

                        deposit1.start();
                        withdraw1.start();
                        deposit2.start();
                        withdraw2.start();

                        deposit1.join();
                        withdraw1.join();
                        deposit2.join();
                        withdraw2.join();

                        System.out.println("Final Balance = " + bank.getBalance(number));
                        new SaveTask(fileManager, bank).start();
                    }
                    case 9 -> {
                        new SaveTask(fileManager, bank).start();
                        running = false;
                    }
                    default ->
                            System.out.println("Invalid option.");
                }
            }
            scanner.close();
    }
}