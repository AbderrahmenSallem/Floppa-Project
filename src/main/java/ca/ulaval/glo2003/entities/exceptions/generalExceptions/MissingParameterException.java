package ca.ulaval.glo2003.entities.exceptions.generalExceptions;

public class MissingParameterException extends RuntimeException {
  public MissingParameterException(String message) {
    super(message);
  }
}
