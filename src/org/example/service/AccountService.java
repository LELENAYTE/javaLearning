package org.example.service;

import org.example.domain.BankAccount;
import org.example.domain.CreditAccount;
import org.example.domain.DebitAccount;
import org.example.domain.User;
import org.example.domain.enums.AccountType;
import org.example.domain.enums.Denomination;
import org.example.exception.AccountNotFoundException;
import org.example.exception.InvalidAmountException;
import org.example.exception.NotEnoughMoneyException;
import org.example.exception.SameAccountTransferException;

import java.util.List;

public class AccountService {

    public long getBalance(List<? extends BankAccount> accounts) {
        long total = 0;
        for (int i = 0; i < accounts.size(); i++) {
            BankAccount account = accounts.get(i);
            long balance = account.getBalance();
            System.out.println(
                    (i + 1) + ". " + account.getAccountType() + " — доступно: " + balance);
            total += balance;
        }
        System.out.println("Общая доступная сумма по всем счетам: " + total);
        return total;
    }

    public void open(User user, AccountType type) {
        BankAccount account;
        if (type == AccountType.DEBIT) {
            account = new DebitAccount(user.getLogin());
        } else if (type == AccountType.CREDIT) {
            account = new CreditAccount(user.getLogin());
        } else {
            throw new IllegalStateException("Неизвестный тип счёта: " + type);
        }
        user.addAccount(account);
    }

    public void deposit(User user, int oneBasedIndex, long amount)
            throws AccountNotFoundException, InvalidAmountException {
        validateAmount(amount);
        BankAccount account = resolveAccount(user, oneBasedIndex);
        account.deposit(amount);
    }

    public void withdraw(User user, int oneBasedIndex, long amount)
            throws AccountNotFoundException, InvalidAmountException, NotEnoughMoneyException {
        validateAmount(amount);
        BankAccount account = resolveAccount(user, oneBasedIndex);
        account.withdraw(amount);
    }

    public void transfer(User user, int fromOneBased, int toOneBased, long amount)
            throws AccountNotFoundException,
                    InvalidAmountException,
                    NotEnoughMoneyException,
                    SameAccountTransferException {
        validateAmount(amount);
        if (fromOneBased == toOneBased) {
            throw new SameAccountTransferException();
        }
        BankAccount from = resolveAccount(user, fromOneBased);
        BankAccount to = resolveAccount(user, toOneBased);
        ensureCanDeposit(to, amount);
        from.withdraw(amount);
        to.deposit(amount);
    }

    private void ensureCanDeposit(BankAccount account, long amount) throws InvalidAmountException {
        if (account instanceof CreditAccount credit) {
            if (credit.getBalance() + amount > CreditAccount.CREDIT_LINE) {
                throw new InvalidAmountException(
                        "Счёт зачисления (кредитный): превышение лимита при переводе.");
            }
        }
    }

    private void validateAmount(long amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Сумма должна быть положительной.");
        }
        if (!Denomination.canHandle(amount)) {
            throw new InvalidAmountException(
                    "Сумма должна быть целым числом, кратным наименьшему номиналу купюр.");
        }
    }

    private BankAccount resolveAccount(User user, int oneBasedIndex) throws AccountNotFoundException {
        List<BankAccount> accounts = user.getAccounts();
        int i = oneBasedIndex - 1;
        if (i < 0 || i >= accounts.size()) {
            throw new AccountNotFoundException(oneBasedIndex);
        }
        return accounts.get(i);
    }
}
