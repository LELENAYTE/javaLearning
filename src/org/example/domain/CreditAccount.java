package org.example.domain;

import org.example.domain.enums.AccountType;
import org.example.exception.InvalidAmountException;
import org.example.exception.NotEnoughMoneyException;

public class CreditAccount extends BankAccount {
    public static final long CREDIT_LINE = 20_000L;

    private long balance;

    public CreditAccount(String ownerLogin) {
        super(ownerLogin);
        this.balance = CREDIT_LINE;
    }

    public long getCreditLine() {
        return CREDIT_LINE;
    }

    @Override
    public AccountType getAccountType() {
        return AccountType.CREDIT;
    }

    @Override
    public long getBalance() {
        return balance;
    }

    @Override
    public void deposit(long amount) throws InvalidAmountException {
        if (balance + amount > CREDIT_LINE) {
            throw new InvalidAmountException(
                    "Зачисление превышает доступный остаток до кредитной линии (" + CREDIT_LINE + ").");
        }
        balance += amount;
    }

    @Override
    public void withdraw(long amount) throws NotEnoughMoneyException {
        if (amount > balance) {
            throw new NotEnoughMoneyException(
                    "Недостаточно доступного лимита на кредитном счёте. Доступно: " + balance);
        }
        balance -= amount;
    }
}
