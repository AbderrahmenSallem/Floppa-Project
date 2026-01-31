package ca.ulaval.glo2003.api.responses;

import ca.ulaval.glo2003.entities.exceptions.productExceptions.InvalidProductPriceException;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;

public class InvalidProductPriceExceptionMapper
    implements ExceptionMapper<InvalidProductPriceException> {

  @Override
  public Response toResponse(InvalidProductPriceException ex) {
    ApiError error = new ApiError("INVALID_PARAMETER", ex.getMessage());

    return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
  }
}
