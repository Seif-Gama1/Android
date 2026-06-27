package com.bankingsys;

import com.bankingsys.bank.Bank;

public class Main {

    public static void main(String[] args) {

        Bank bank = new Bank();

        bank.createAccount("100", "Alice");
        bank.createAccount("200", "Bob");

        bank.deposit("100", 1000);

        bank.transfer("100", "200", 300);

        System.out.println(bank.checkBalance("100"));
        System.out.println(bank.checkBalance("200"));
    }
}