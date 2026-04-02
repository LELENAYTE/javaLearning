package org.example.exception;

public class InvalidPasswordException extends Exception {
    public InvalidPasswordException() {
        super("Неверный пароль.");
    }
}
