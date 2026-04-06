package org.example.domain;

import org.example.domain.enums.AccountType;
import org.example.exception.NotEnoughMoneyException;

public class DebitAccount extends BankAccount {
    private long balance;

    public DebitAccount(String ownerLogin) {
        super(ownerLogin);
        this.balance = 0;
    }

    @Override
    public AccountType getAccountType() {
        return AccountType.DEBIT;
    }

    @Override
    public long getBalance() {
        return balance;
    }

    @Override
    public void deposit(long amount) {
        balance += amount;
    }

    @Override
    public void withdraw(long amount) throws NotEnoughMoneyException {
        if (amount > balance) {
            throw new NotEnoughMoneyException(
                    "Недостаточно средств на дебетовом счёте. Доступно: " + balance);
        }
        balance -= amount;
    }
}
