package com.bank.model;

/* © Copyright 2026 Olivier Planson. All rights reserved. Reproduction prohibited. Made with IBM Bob. */

import java.util.Objects;

/**
 * Account entity representing a bank account.
 * 
 * TODO: Complete this class by implementing:
 * 1. Constructors (default and parameterized)
 * 2. Getters and setters for all fields
 * 3. toString() method for debugging
 */
public class Account {
    
    private Long id;
    private String number;
    private double balance;
    private String type; // CHECKING or SAVINGS
    private Long clientId;
    
    public Account() {

    }

    // Parameters: number, balance, type, clientId
    public Account(String number, double balance, String type, Long clientId) {
        this.number = number;
        this.balance = balance;
        this.type = type;
        this.clientId = clientId;
    }

    public Account(Long id, String number, double balance, String type, Long clientId) {
        this(number, balance, type, clientId);
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    // Include id, number, balance, type, and clientId
    @Override
    public String toString() {
        return "Account: " + id + " " + number + " " + balance + " " + type + " " + clientId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return Objects.equals(id, account.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}

// Made with Bob
