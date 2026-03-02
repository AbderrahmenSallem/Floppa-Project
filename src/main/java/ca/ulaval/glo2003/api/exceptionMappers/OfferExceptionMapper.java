package ca.ulaval.glo2003.api.exceptionMappers;

import ca.ulaval.glo2003.api.responses.ApiErrorResponse;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.BuyerOfferOnProductAlreadyExistsException;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.InvalidMessageLengthException;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.InvalidOfferAmountException;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.OfferException;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class OfferExceptionMapper implements ExceptionMapper<OfferException> {

  @Override
  public Response toResponse(OfferException ex) {
    String errorType;
    Response.Status status;

    if (ex instanceof InvalidOfferAmountException) {
      errorType = "INVALID_PARAMETER";
      status = Response.Status.BAD_REQUEST;
    } else if (ex instanceof InvalidMessageLengthException) {
      errorType = "INVALID_PARAMETER";
      status = Response.Status.BAD_REQUEST;
    } else if (ex instanceof BuyerOfferOnProductAlreadyExistsException) {
      errorType = "ALREADY_EXISTS";
      status = Response.Status.CONFLICT;
    } else {
      errorType = "OFFER_ERROR";
      status = Response.Status.INTERNAL_SERVER_ERROR;
    }

    ApiErrorResponse error = new ApiErrorResponse(errorType, ex.getMessage());
    return Response.status(status).entity(error).build();
  }
}
