package ca.ulaval.glo2003.entities.exceptions.sellerExceptions;

public class SellerAlreadyExistsException extends RuntimeException {
  public SellerAlreadyExistsException(String message) {
    super(message);
  }
}
