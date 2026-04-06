package org.example.exception;

public class UserAlreadyExistsException extends Exception {
    public UserAlreadyExistsException(String login) {
        super("Логин \"" + login + "\" уже занят.");
    }
}
