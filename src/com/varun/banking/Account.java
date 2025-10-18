package com.varun.banking;

public class Account {
    String accountid;
    int balance=0;

//    public Account(String accountid,int balance){
//        this.accountid = accountid;
//        this.balance = balance;
//    }
    public String get_accountid() {
        return this.accountid;
    }

    public void set_accountid(String id) {
        this.accountid = id;
    }

    public int get_balance() {
        return balance;
    }

    public void setBalance(int balance) {
        if(balance<0){
            System.out.println("Balance cannot be negative");
        }
        this.balance = balance;
    }
}
