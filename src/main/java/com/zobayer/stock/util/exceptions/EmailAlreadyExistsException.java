package com.zobayer.stock.util.exceptions;

/**
 * @author zobayer
 * @version 1.0
 * @since 12/7/15
 */
public class EmailAlreadyExistsException extends RuntimeException {

    public EmailAlreadyExistsException() {}

    public EmailAlreadyExistsException(String message) {
        super(message);
    }

    public EmailAlreadyExistsException(Throwable cause) {
        super(cause);
    }

    public EmailAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }
}
