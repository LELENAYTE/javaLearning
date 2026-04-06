package org.example.exception;

public class SameAccountTransferException extends Exception {
    public SameAccountTransferException() {
        super("Нельзя перевести средства на тот же счёт.");
    }
}
