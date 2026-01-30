package ca.ulaval.glo2003.api.responses;

import jakarta.json.bind.JsonbException;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;

public class JasonMappingCategoryExceptionMapper implements ExceptionMapper<ProcessingException> {

  @Override
  public Response toResponse(ProcessingException ex) {
    Throwable cause = ex.getCause();
    while (cause != null && !(cause instanceof JsonbException)) {
      cause = cause.getCause();
    }

    String rawMessage =
        cause == null || cause.getMessage() == null ? "" : cause.getMessage().toLowerCase();

    boolean isCategoryError =
        rawMessage.contains("category") || rawMessage.contains("productcategory");

    String message = isCategoryError ? "category is invalid" : "Invalid request payload";

    ApiError error = new ApiError("INVALID_ARGUMENT", message);

    return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
  }
}
