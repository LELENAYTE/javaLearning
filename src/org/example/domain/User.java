package org.example.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class User {
    private final String login;
    private String password;
    private final List<BankAccount> accounts = new ArrayList<>();

    public User(String login, String password) {
        this.login = login;
        this.password = password;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<BankAccount> getAccounts() {
        return Collections.unmodifiableList(accounts);
    }

    public void addAccount(BankAccount account) {
        accounts.add(account);
    }
}
