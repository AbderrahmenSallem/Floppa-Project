package ca.ulaval.glo2003.api.exceptionmappers.requests;

import ca.ulaval.glo2003.api.responses.ApiErrorResponse;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Path;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.stream.StreamSupport;

@Provider
public class RequestValidationExceptionMapper
    implements ExceptionMapper<ConstraintViolationException> {

  @Override
  public Response toResponse(ConstraintViolationException exception) {

    ConstraintViolation<?> violation = exception.getConstraintViolations().iterator().next();

    String field =
        StreamSupport.stream(violation.getPropertyPath().spliterator(), false)
            .reduce((first, second) -> second)
            .map(Path.Node::getName)
            .orElse("parameter");

    String errorCode =
        violation.getInvalidValue() == null ? "MISSING_PARAMETER" : "INVALID_PARAMETER";

    String description = field + " is required";

    return Response.status(Response.Status.BAD_REQUEST)
        .entity(new ApiErrorResponse(errorCode, description))
        .build();
  }
}
