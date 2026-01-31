package ca.ulaval.glo2003.entities.exceptions.productExceptions;

public class InvalidProductTitleException extends RuntimeException {
  public InvalidProductTitleException(String message) {
    super(message);
  }
}
