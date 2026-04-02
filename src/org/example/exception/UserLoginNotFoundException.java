package org.example.exception;

public class UserLoginNotFoundException extends Exception {
    public UserLoginNotFoundException(String login) {
        super("Пользователь с логином \"" + login + "\" не найден.");
    }
}
