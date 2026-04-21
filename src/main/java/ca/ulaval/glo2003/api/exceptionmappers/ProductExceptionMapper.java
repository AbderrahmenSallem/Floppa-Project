package ca.ulaval.glo2003.api.exceptionmappers;

import ca.ulaval.glo2003.api.responses.ApiErrorResponse;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.InvalidProductPriceException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductAlreadySoldException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductNotFoundException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductNotOwnedBySellerException;
import ca.ulaval.glo2003.monitoring.ErrorReporting;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ProductExceptionMapper implements ExceptionMapper<ProductException> {

  @Override
  public Response toResponse(ProductException ex) {
    return switch (ex) {
      case InvalidProductPriceException e -> error(
          "INVALID_PARAMETER", Response.Status.BAD_REQUEST, e);
      case ProductNotFoundException e -> error("NOT_FOUND", Response.Status.NOT_FOUND, e);
      case ProductAlreadySoldException e -> error("NOT_PERMITTED", Response.Status.CONFLICT, e);
      case ProductNotOwnedBySellerException e -> error(
          "NOT_PERMITTED", Response.Status.FORBIDDEN, e);
      default -> error("PRODUCT_ERROR", Response.Status.INTERNAL_SERVER_ERROR, ex);
    };
  }

  private Response error(String errorType, Response.Status status, Exception ex) {
    ErrorReporting.captureServerError(ex, status);
    return Response.status(status).entity(new ApiErrorResponse(errorType, ex.getMessage())).build();
  }
}
