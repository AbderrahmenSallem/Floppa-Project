package ca.ulaval.glo2003.entities.exceptions;

public class InvalidSellerAgeException extends RuntimeException {
  public InvalidSellerAgeException() {
    super();
  }

  public InvalidSellerAgeException(String message) {
    super(message);
  }
}
