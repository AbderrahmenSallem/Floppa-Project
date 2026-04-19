package ca.ulaval.glo2003.entities.exceptions.productexceptions;

public class ProductNotOwnedBySellerException extends ProductException {
  public ProductNotOwnedBySellerException(String message) {
    super(message);
  }
}
