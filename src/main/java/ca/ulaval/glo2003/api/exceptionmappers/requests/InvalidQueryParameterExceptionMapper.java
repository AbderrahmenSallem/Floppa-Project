package ca.ulaval.glo2003.api.exceptionmappers.requests;

import ca.ulaval.glo2003.api.exceptions.InvalidQueryParameterException;
import ca.ulaval.glo2003.api.responses.ApiErrorResponse;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class InvalidQueryParameterExceptionMapper
    implements ExceptionMapper<InvalidQueryParameterException> {

  @Override
  public Response toResponse(InvalidQueryParameterException ex) {
    return Response.status(Response.Status.BAD_REQUEST)
        .entity(new ApiErrorResponse("INVALID_PARAMETER", ex.getMessage()))
        .build();
  }
}
