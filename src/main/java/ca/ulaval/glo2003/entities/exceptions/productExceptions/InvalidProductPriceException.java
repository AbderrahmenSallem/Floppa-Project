package ca.ulaval.glo2003.entities.exceptions.productExceptions;

public class InvalidProductPriceException extends RuntimeException {
  public InvalidProductPriceException(String message) {
    super(message);
  }
}
