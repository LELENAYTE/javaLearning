package org.example.controller;

import org.example.domain.BankAccount;
import org.example.domain.User;
import org.example.domain.enums.AccountType;
import org.example.domain.enums.Denomination;
import org.example.exception.AccountNotFoundException;
import org.example.exception.InvalidAmountException;
import org.example.exception.InvalidAmountException;
import org.example.exception.InvalidCredentialsException;
import org.example.exception.InvalidPasswordException;
import org.example.exception.NotEnoughMoneyException;
import org.example.exception.SameAccountTransferException;
import org.example.exception.UserAlreadyExistsException;
import org.example.exception.UserLoginNotFoundException;
import org.example.service.AccountService;
import org.example.service.UserService;

import java.util.Scanner;

public class ATM {
    private final UserService userService;
    private final AccountService accountService;
    private final Scanner scanner;

    public ATM(UserService userService, AccountService accountService) {
        this.userService = userService;
        this.accountService = accountService;
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        System.out.println("=== Банкомат ===");
        boolean quit = false;
        while (!quit) {
            User user = authenticateOrQuit();
            if (user == null) {
                quit = true;
                continue;
            }
            mainMenuLoop(user);
        }
        System.out.println("До свидания.");
    }

    private User authenticateOrQuit() {
        while (true) {
            System.out.println("\n--- Вход в систему ---");
            System.out.println("1. Вход (sign in)");
            System.out.println("2. Регистрация (sign up)");
            System.out.println("0. Выход из приложения");
            System.out.print("Выберите пункт: ");

            String choice = scanner.next();
            switch (choice) {
                case "1":
                    try {
                        return signInFlow();
                    } catch (UserLoginNotFoundException
                            | InvalidPasswordException
                            | InvalidCredentialsException e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;
                case "2":
                    try {
                        return signUpFlow();
                    } catch (UserAlreadyExistsException | InvalidCredentialsException e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;
                case "0":
                    return null;
                default:
                    System.out.println("Неверный пункт меню.");
            }
        }
    }

    private User signInFlow() throws UserLoginNotFoundException, InvalidPasswordException, InvalidCredentialsException {
        System.out.print("Логин: ");
        String login = scanner.next();
        System.out.print("Пароль: ");
        String password = scanner.next();
        User user = userService.signIn(login, password);
        System.out.println("Добро пожаловать, " + user.getLogin() + "!");
        return user;
    }

    private User signUpFlow() throws UserAlreadyExistsException, InvalidCredentialsException {
        System.out.print("Новый логин: ");
        String login = scanner.next();
        System.out.print("Пароль: ");
        String password = scanner.next();
        User user = userService.signUp(login, password);
        System.out.println("Регистрация успешна. Добро пожаловать, " + user.getLogin() + "!");
        return user;
    }

    private void mainMenuLoop(User user) {
        boolean inSession = true;
        while (inSession) {
            System.out.println("\n--- Меню банкомата ---");
            System.out.println("1. Показать баланс по всем счетам");
            System.out.println("2. Внести деньги");
            System.out.println("3. Снять деньги");
            System.out.println("4. Завести счёт (дебет / кредит)");
            System.out.println("5. Перевод между счетами");
            System.out.println("6. Выйти в меню входа");
            System.out.print("Выберите пункт: ");

            String choice = scanner.next();
            switch (choice) {
                case "1":
                    if (user.getAccounts().isEmpty()) {
                        System.out.println("У вас пока нет счетов. Откройте счёт (пункт 4).");
                    } else {
                        accountService.getBalance(user.getAccounts());
                    }
                    break;
                case "2":
                    handleDeposit(user);
                    break;
                case "3":
                    handleWithdraw(user);
                    break;
                case "4":
                    handleOpenAccount(user);
                    break;
                case "5":
                    handleTransfer(user);
                    break;
                case "6":
                    System.out.println("Выход из сессии.");
                    inSession = false;
                    break;
                default:
                    System.out.println("Неверный пункт меню.");
            }
        }
    }

    private void handleDeposit(User user) {
        if (user.getAccounts().isEmpty()) {
            System.out.println("Нет счетов для пополнения. Сначала откройте счёт.");
            return;
        }
        try {
            int index = readAccountIndex(user, "Внесение");
            long amount = readValidAmount();
            accountService.deposit(user, index, amount);
            System.out.println("Успешно внесено: " + amount);
        } catch (AccountNotFoundException | InvalidAmountException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void handleWithdraw(User user) {
        if (user.getAccounts().isEmpty()) {
            System.out.println("Нет счетов для снятия. Сначала откройте счёт.");
            return;
        }
        try {
            int index = readAccountIndex(user, "Снятие");
            long amount = readValidAmount();
            accountService.withdraw(user, index, amount);
            dispenseMoney(amount);
        } catch (AccountNotFoundException | InvalidAmountException | NotEnoughMoneyException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void handleOpenAccount(User user) {
        try {
            System.out.println("Тип счёта: 1 — дебет, 2 — кредит");
            System.out.print("> ");
            String typeChoice = scanner.next();
            AccountType type;
            if ("1".equals(typeChoice)) {
                type = AccountType.DEBIT;
            } else if ("2".equals(typeChoice)) {
                type = AccountType.CREDIT;
            } else {
                System.out.println("Неверный тип счёта.");
                return;
            }
            accountService.open(user, type);
            System.out.println("Счёт открыт: " + type);
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void handleTransfer(User user) {
        try {
            if (user.getAccounts().size() < 2) {
                System.out.println("Для перевода нужно минимум два счёта.");
                return;
            }
            System.out.println("Счёт списания:");
            int from = readAccountIndex(user, "Перевод");
            System.out.println("Счёт зачисления:");
            int to = readAccountIndex(user, "Перевод");
            long amount = readValidAmount();
            accountService.transfer(user, from, to, amount);
            System.out.println("Перевод выполнен: " + amount);
        } catch (AccountNotFoundException
                | InvalidAmountException
                | NotEnoughMoneyException
                | SameAccountTransferException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private int readAccountIndex(User user, String actionTitle) throws AccountNotFoundException {
        if (user.getAccounts().isEmpty()) {
            throw new AccountNotFoundException(0);
        }
        System.out.println(actionTitle + ". Доступные счета:");
        for (int i = 0; i < user.getAccounts().size(); i++) {
            BankAccount acc = user.getAccounts().get(i);
            System.out.println((i + 1) + ". " + acc.getAccountType() + " — " + acc.getBalance());
        }
        System.out.print("Номер счёта (1.." + user.getAccounts().size() + "): ");
        if (!scanner.hasNextInt()) {
            scanner.next();
            throw new AccountNotFoundException(-1);
        }
        int index = scanner.nextInt();
        if (index < 1 || index > user.getAccounts().size()) {
            throw new AccountNotFoundException(index);
        }
        return index;
    }

    private void dispenseMoney(long amount) {
        System.out.println("Выдача купюр:");
        long remaining = amount;
        for (Denomination d : Denomination.values()) {
            long count = remaining / d.getValue();
            if (count > 0) {
                System.out.println(d.getValue() + " x " + count);
                remaining %= d.getValue();
            }
        }
        System.out.println("Всего выдано: " + amount);
    }

    private long readValidAmount() {
        while (true) {
            System.out.println("Введите сумму (целое число, кратное номиналам купюр):");
            System.out.print("> ");
            if (scanner.hasNextLong()) {
                long amount = scanner.nextLong();
                try {
                    if (amount <= 0) {
                        throw new InvalidAmountException("Сумма должна быть положительной.");
                    }
                    if (!Denomination.canHandle(amount)) {
                        throw new InvalidAmountException(
                                "Сумма должна быть кратна наименьшему номиналу купюр.");
                    }
                    return amount;
                } catch (InvalidAmountException e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }
            } else {
                scanner.next();
                System.out.println("Введите целое число.");
            }
        }
    }
}
