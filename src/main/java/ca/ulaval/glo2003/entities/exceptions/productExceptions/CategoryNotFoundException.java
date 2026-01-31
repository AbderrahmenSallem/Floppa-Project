package ca.ulaval.glo2003.entities.exceptions.productExceptions;

public class CategoryNotFoundException extends RuntimeException {
  public CategoryNotFoundException(String message) {
    super(message);
  }
}
