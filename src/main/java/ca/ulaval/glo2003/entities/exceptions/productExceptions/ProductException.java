package ca.ulaval.glo2003.entities.exceptions.productexceptions;

public class ProductException extends RuntimeException {
  public ProductException() {
    super();
  }

  public ProductException(String message) {
    super(message);
  }
}
