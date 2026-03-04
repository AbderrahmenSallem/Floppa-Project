package ca.ulaval.glo2003.api.exceptions;

public class InvalidQueryParameterException extends RuntimeException {
  public InvalidQueryParameterException(String message) {
    super(message);
  }
}
