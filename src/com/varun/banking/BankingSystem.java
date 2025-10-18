package com.varun.banking;

import java.util.*;

public class BankingSystem {

    HashMap<String, Account > accounts = new HashMap<>();
    List<transactions> transactions_list = new ArrayList<>();
    private int count = 0;
    private String unique_id(){
        this.count = this.count+1;
        return "ACC"+this.count;
    }
    public String createAccount(int timestamp, int initialDeposit){
            if(initialDeposit<0){
                return null;
            }
            Account acc = new Account();
            acc.set_accountid(unique_id());
            acc.setBalance(initialDeposit);
            String id = acc.get_accountid();
            accounts.put(id,acc);
            transactions t = new transactions(timestamp,acc.accountid,"","create",initialDeposit);
            transactions_list.add(t.record(timestamp,acc.accountid,"","create",initialDeposit));
            return id;
    }


    boolean deposit(int timestamp, String accountId, int amount) {
        if(accountId.equals("")) {
            return false;
        }
        Account acc = accounts.get(accountId);
        if(acc == null){
            return false;
        }

        int total_balance = acc.get_balance() + amount;
        acc.setBalance(total_balance);
        accounts.put(acc.accountid,acc);
        transactions t = new transactions(timestamp,acc.accountid,"","deposit",acc.balance);
        transactions_list.add(t.record(timestamp,acc.accountid,"","deposit",acc.balance));
        return true;

    }


    boolean withdraw(int timestamp, String accountId, int amount) {
        Account acc = accounts.get(accountId);
        if(acc == null){
            return false;
        }
        if(getBalance(timestamp,accountId)<amount){
            return false;
        }

        int rem = acc.get_balance() - amount;
        acc.setBalance(rem);

        transactions t = new transactions(timestamp,acc.accountid,"","withdraw",acc.balance);
        transactions_list.add(t.record(timestamp,acc.accountid,"","withdraw",acc.balance));

        return true;
    }

    boolean transfer(int timestamp, String fromAccountId, String toAccountId, int amount) {
        if(toAccountId.equals(fromAccountId)) {
            return false;
        }
        Account account1 = accounts.get(fromAccountId);
        Account account2 = accounts.get(toAccountId);
        if(account1==null || account2==null){
            return false;
        }
        if(amount > account1.balance) return false;

        int balance_1 = account1.balance - amount;
        account1.setBalance(balance_1);
        int balance_2 = account2.balance + account1.balance;
        account2.setBalance(balance_2);

        transactions t = new transactions(timestamp,fromAccountId,toAccountId,"transfer",amount);
        transactions_list.add(t.record(timestamp,fromAccountId,toAccountId,"transfer",amount));

        return true;
    }

    public List<String> getTopNSpenders(int timestamp,int n){
        if(accounts.isEmpty()){
            return new ArrayList<>();
        }
        // Min-heap that keeps top N spenders (by balance)
        PriorityQueue<Account> queue = new PriorityQueue<>((a, b) -> Integer.compare(a.get_balance(), b.get_balance()));
        for (String id : accounts.keySet()) {
            Account acc = accounts.get(id);
            // simple safety checks
            if (acc == null || acc.get_balance() <= 0) continue;
            queue.offer(acc);
            if (queue.size() > n) {
                queue.poll(); // remove smallest balance
            }
        }

        // Extract top spenders in descending order
        List<String> topSpenders = new ArrayList<>();
        while (!queue.isEmpty()) {
            topSpenders.add(queue.poll().get_accountid());
        }
        Collections.reverse(topSpenders); // because we used a min-heap

        return topSpenders;

    }

    public List<transactions> getTransactions(Integer fromTimestamp, Integer toTimestamp, String sourceAccountId, String targetAccountId, Integer minAmount, Integer maxAmount) {
        List<transactions> filteredTransactions = new ArrayList<>();
        
        for (transactions transaction : transactions_list) {
            // Filter by timestamp range
            if (fromTimestamp != null && transaction.getTimestamp() < fromTimestamp) {
                continue;
            }
            if (toTimestamp != null && transaction.getTimestamp() > toTimestamp) {
                continue;
            }
            
            // Filter by source account
            if (sourceAccountId != null && !sourceAccountId.equals(transaction.getFrom())) {
                continue;
            }
            
            // Filter by target account
            if (targetAccountId != null && !targetAccountId.equals(transaction.getTo())) {
                continue;
            }
            
            // Filter by amount range
            if (minAmount != null && transaction.getAmount() < minAmount) {
                continue;
            }
            if (maxAmount != null && transaction.getAmount() > maxAmount) {
                continue;
            }
            
            filteredTransactions.add(transaction);
        }
        
        return filteredTransactions;
    }

    public int getBalance(int timestamp, String accountId) {
        Account acc = accounts.get(accountId);
        if(acc==null) {
            return 0;
        }

        transactions t = new transactions(timestamp,accountId,"","getbalance",acc.balance);
        transactions_list.add(t.record(timestamp,accountId,"","getbalance",acc.balance));
        return acc.balance;
    }


}


