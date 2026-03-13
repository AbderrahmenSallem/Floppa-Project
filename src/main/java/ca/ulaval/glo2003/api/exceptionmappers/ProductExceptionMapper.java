package ca.ulaval.glo2003.api.exceptionmappers;

import ca.ulaval.glo2003.api.responses.ApiErrorResponse;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.InvalidProductPriceException;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.ProductAlreadySoldException;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.ProductException;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.ProductNotFoundException;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ProductExceptionMapper implements ExceptionMapper<ProductException> {

  @Override
  public Response toResponse(ProductException ex) {
    String errorType;
    Response.Status status;

    if (ex instanceof InvalidProductPriceException) {
      errorType = "INVALID_PARAMETER";
      status = Response.Status.BAD_REQUEST;
    } else if (ex instanceof ProductNotFoundException) {
      errorType = "NOT_FOUND";
      status = Response.Status.NOT_FOUND;
    } else if (ex instanceof ProductAlreadySoldException) {
      errorType = "NOT_PERMITTED";
      status = Response.Status.CONFLICT;
    } else {
      errorType = "PRODUCT_ERROR";
      status = Response.Status.INTERNAL_SERVER_ERROR;
    }

    ApiErrorResponse error = new ApiErrorResponse(errorType, ex.getMessage());
    return Response.status(status).entity(error).build();
  }
}
