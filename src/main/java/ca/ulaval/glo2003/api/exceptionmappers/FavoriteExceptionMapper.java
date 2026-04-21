package ca.ulaval.glo2003.api.exceptionmappers;

import ca.ulaval.glo2003.api.responses.ApiErrorResponse;
import ca.ulaval.glo2003.entities.exceptions.favoriteexceptions.FavoriteException;
import ca.ulaval.glo2003.entities.exceptions.favoriteexceptions.ProductAlreadyInFavoritesException;
import ca.ulaval.glo2003.entities.exceptions.favoriteexceptions.ProductNotInFavoritesException;
import ca.ulaval.glo2003.monitoring.ErrorReporting;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class FavoriteExceptionMapper implements ExceptionMapper<FavoriteException> {

  @Override
  public Response toResponse(FavoriteException ex) {
    String errorType;
    Response.Status status;

    if (ex instanceof ProductAlreadyInFavoritesException) {
      errorType = "ALREADY_EXISTS";
      status = Response.Status.CONFLICT;
    } else if (ex instanceof ProductNotInFavoritesException) {
      errorType = "NOT_FOUND";
      status = Response.Status.NOT_FOUND;
    } else {
      errorType = "FAVORITE_ERROR";
      status = Response.Status.INTERNAL_SERVER_ERROR;
    }

    ErrorReporting.captureServerError(ex, status);

    ApiErrorResponse error = new ApiErrorResponse(errorType, ex.getMessage());
    return Response.status(status).entity(error).build();
  }
}
