package com.test.kotak.exception;

// Thrown when the user breaks a game rule. The message is shown on the console.
public class GameException extends RuntimeException {
    public GameException(String message) {
        super(message);
    }
}
