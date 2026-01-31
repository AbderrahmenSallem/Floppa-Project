package ca.ulaval.glo2003.entities.exceptions.productExceptions;

public class InvalidProductDescriptionException extends RuntimeException {
  public InvalidProductDescriptionException(String message) {
    super(message);
  }
}
