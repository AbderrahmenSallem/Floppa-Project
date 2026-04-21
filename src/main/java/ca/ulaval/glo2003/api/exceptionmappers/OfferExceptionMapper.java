package ca.ulaval.glo2003.api.exceptionmappers;

import ca.ulaval.glo2003.api.responses.ApiErrorResponse;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.*;
import ca.ulaval.glo2003.monitoring.ErrorReporting;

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
    } else if (ex instanceof NoOfferOnProductByBuyerException) {
      errorType = "NOT_FOUND";
      status = Response.Status.NOT_FOUND;
    } else {
      errorType = "OFFER_ERROR";
      status = Response.Status.INTERNAL_SERVER_ERROR;
    }

    ErrorReporting.captureServerError(ex, status);

    ApiErrorResponse error = new ApiErrorResponse(errorType, ex.getMessage());
    return Response.status(status).entity(error).build();
  }
}
