package ca.ulaval.glo2003.entities.exceptions.productExceptions;

public class ProductNotFoundException extends RuntimeException {
  public ProductNotFoundException(String message) {
    super(message);
  }
}
