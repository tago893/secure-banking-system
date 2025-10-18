package com.varun.banking;

public class transactions {
    String from = "";
    int timestamp;
    int amount;
    String to;
    String type;
    public transactions(int timestamp, String from, String to, String type, int amount){
        this.timestamp = timestamp;
        this.from = from;
        this.to = to;
        this.type = type;
        this.amount = amount;
    }
    public int getTimestamp() { return timestamp; }
    public String getFrom() { return from; }
    public String getTo() { return to; }
    public String getType() { return type; }
    public int getAmount() { return amount; }


    public transactions record(int timestamp, String from, String to, String type, int amount) {
        return new transactions(timestamp, from, to, type, amount);
    }


}
