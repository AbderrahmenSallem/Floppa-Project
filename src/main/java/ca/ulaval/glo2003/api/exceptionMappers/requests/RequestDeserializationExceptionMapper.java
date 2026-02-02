package ca.ulaval.glo2003.api.exceptionMappers.requests;

import ca.ulaval.glo2003.api.responses.ApiErrorResponse;

import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class RequestDeserializationExceptionMapper implements ExceptionMapper<ProcessingException> {

  @Override
  public Response toResponse(ProcessingException ex) {
    return Response.status(Response.Status.BAD_REQUEST)
        .entity(new ApiErrorResponse("INVALID_PARAMETER", "Invalid request format"))
        .build();
  }
}
