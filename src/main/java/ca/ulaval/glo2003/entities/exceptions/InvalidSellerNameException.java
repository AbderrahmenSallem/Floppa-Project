package ca.ulaval.glo2003.entities.exceptions;

public class InvalidSellerNameException extends RuntimeException {
    public InvalidSellerNameException(String message) {
        super(message);
    }
}
