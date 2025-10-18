package com.varun;
import com.varun.banking.*;

public class Main {
    public static void main(String[] args) {
        BankingSystem bank = new BankingSystem();
        String acc1 = bank.createAccount(1,500);
        String acc2 = bank.createAccount(2,300);

        System.out.println(acc2);

    }
}
