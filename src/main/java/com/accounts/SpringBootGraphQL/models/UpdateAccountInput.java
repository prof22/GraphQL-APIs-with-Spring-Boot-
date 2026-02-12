package com.accounts.SpringBootGraphQL.models;

public class UpdateAccountInput {
    private Double balance;  // Nullable
    private String ownerName; // Nullable

    // Getters and Setters
    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
}
