package ca.ulaval.glo2003.entities.exceptions;

public class InvalidProductTitleException extends RuntimeException {
    public InvalidProductTitleException(String message) {
        super(message);
    }
}
