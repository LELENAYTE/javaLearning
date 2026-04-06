package org.example.exception;

public class AccountNotFoundException extends Exception {
    public AccountNotFoundException(int displayIndex) {
        super("Счёт с номером " + displayIndex + " не найден.");
    }
}
