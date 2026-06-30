package ru.kata.spring.boot_security.demo.exception;

// Исключение для случая когда пытаются создать пользователя с уже существующим username
public class UsernameAlreadyExistsException extends RuntimeException {

    public UsernameAlreadyExistsException(String message) {
        super(message);
    }

    // с исключением которое вызвало это исключение
    public UsernameAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }
}
