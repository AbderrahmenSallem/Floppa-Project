package ca.ulaval.glo2003.api.exceptionmappers;

import ca.ulaval.glo2003.api.responses.ApiErrorResponse;
import ca.ulaval.glo2003.monitoring.ErrorReporting;

import jakarta.ws.rs.NotAllowedException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

/**
 * Attrape les erreurs non traitées par les autres mappers. Les erreurs de routage Jakarta/Jersey du
 * type {@link NotFoundException} (404) et {@link NotAllowedException} (405) sont renvoyées telles
 * quelles sans rapport Sentry.
 */
@Provider
public class UnhandledThrowableMapper implements ExceptionMapper<Throwable> {

  @Override
  public Response toResponse(Throwable throwable) {
    if (throwable instanceof NotFoundException || throwable instanceof NotAllowedException) {
      return propagateWebApplicationResponse(throwable);
    }
    ErrorReporting.captureUnhandled(throwable);
    ApiErrorResponse body = new ApiErrorResponse("INTERNAL_ERROR", "An unexpected error occurred");
    return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(body).build();
  }

  private static Response propagateWebApplicationResponse(Throwable throwable) {
    if (throwable instanceof WebApplicationException webApplicationException) {
      Response response = webApplicationException.getResponse();
      return response != null ? response : Response.serverError().build();
    }
    return Response.serverError().build();
  }
}
