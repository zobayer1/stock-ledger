package com.zobayer.stock.util.exceptions;

/**
 * @author zobayer
 * @version 1.0
 * @since 12/7/15
 */
public class UserAlreadyExistsException extends RuntimeException {

    public UserAlreadyExistsException() {}

    public UserAlreadyExistsException(String message) {
        super(message);
    }

    public UserAlreadyExistsException(Throwable cause) {
        super(cause);
    }

    public UserAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }
}
