package com.example.servicesmanager.Models;

public class Account {
    
    private int id;
    private double balance;
    
    public Account() {
    }

    public Account(int id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount){
        if(amount>0){
            amount -= amount*0.02;
            balance += amount;
        }
    }

}
