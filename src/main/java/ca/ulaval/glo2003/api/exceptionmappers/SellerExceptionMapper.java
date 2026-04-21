package ca.ulaval.glo2003.api.exceptionmappers;

import ca.ulaval.glo2003.api.responses.ApiErrorResponse;
import ca.ulaval.glo2003.entities.exceptions.sellerexceptions.InvalidSellerAgeException;
import ca.ulaval.glo2003.entities.exceptions.sellerexceptions.SellerException;
import ca.ulaval.glo2003.entities.exceptions.sellerexceptions.SellerNotFoundException;
import ca.ulaval.glo2003.monitoring.ErrorReporting;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class SellerExceptionMapper implements ExceptionMapper<SellerException> {

  @Override
  public Response toResponse(SellerException ex) {

    String errorType;
    Response.Status status;

    if (ex instanceof SellerNotFoundException) {
      errorType = "NOT_FOUND";
      status = Response.Status.NOT_FOUND;
    } else if (ex instanceof InvalidSellerAgeException) {
      errorType = "INVALID_PARAMETER";
      status = Response.Status.BAD_REQUEST;
    } else {
      errorType = "SELLER_ERROR";
      status = Response.Status.INTERNAL_SERVER_ERROR;
    }

    ErrorReporting.captureServerError(ex, status);

    ApiErrorResponse error = new ApiErrorResponse(errorType, ex.getMessage());
    return Response.status(status).entity(error).build();
  }
}
