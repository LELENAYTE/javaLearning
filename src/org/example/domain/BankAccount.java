package org.example.domain;

import org.example.domain.enums.AccountType;
import org.example.exception.InvalidAmountException;
import org.example.exception.NotEnoughMoneyException;

public abstract class BankAccount {
    protected final String ownerLogin;

    protected BankAccount(String ownerLogin) {
        this.ownerLogin = ownerLogin;
    }

    public String getOwnerLogin() {
        return ownerLogin;
    }

    public abstract AccountType getAccountType();

    public abstract long getBalance();

    public abstract void deposit(long amount) throws InvalidAmountException;

    public abstract void withdraw(long amount) throws NotEnoughMoneyException;
}
