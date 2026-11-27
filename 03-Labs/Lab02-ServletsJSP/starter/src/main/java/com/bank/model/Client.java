package com.bank.model;

/* © Copyright 2026 Olivier Planson. All rights reserved. Reproduction prohibited. Made with IBM Bob. */

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Client entity representing a bank customer.
 * 
 * TODO: Complete this class by implementing:
 * 1. Constructors (default and parameterized)
 * 2. Getters and setters for all fields
 * 3. toString() method for debugging
 */
public class Client {
    
    private Long id;
    private String name;
    private String email;
    private List<Account> accounts;


    // Initialize the accounts list to avoid NullPointerException
    public Client() {
        this.accounts = new ArrayList<>();
    }
    
    // Don't forget to initialize the accounts list
    public Client(String name, String email) {
        this();
        this.name = name;
        this.email = email;
    }

    public Client(Long id, String name, String email) {
        this(name, email);
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }

    public void addAccount(Account account) {
        Objects.requireNonNull(account);
        account.setClientId(id);
        accounts.add(account);
    }

    public void removeAccount(Account account) {
        Objects.requireNonNull(account);
        accounts.remove(account);
    }
    
    
    // TODO: Add toString() method
    // Include id, name, email, and number of accounts
    @Override
    public String toString() {
        return "Client: " + id + " " + name + " " + email + " " + accounts.size();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Client client = (Client) o;
        return Objects.equals(id, client.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}

// Made with THEO
