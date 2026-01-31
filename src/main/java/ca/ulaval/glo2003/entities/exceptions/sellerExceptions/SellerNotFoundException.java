package ca.ulaval.glo2003.entities.exceptions.sellerExceptions;

public class SellerNotFoundException extends RuntimeException {
  public SellerNotFoundException(String message) {
    super(message);
  }
}
