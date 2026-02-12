package com.accounts.SpringBootGraphQL.models;

import java.util.UUID;

public class BankAccount {
    private UUID id;
    private String accountNumber;
    private double balance;
    private String ownerName;

    public BankAccount() {}

    public BankAccount(String accountNumber, double balance, String ownerName) {
        this.id = UUID.randomUUID();
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.ownerName = ownerName;
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
}
