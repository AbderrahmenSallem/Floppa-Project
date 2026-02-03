package ca.ulaval.glo2003.api.resources;

import ca.ulaval.glo2003.api.requests.CreateProductRequest;
import ca.ulaval.glo2003.application.assemblers.ProductAssembler;
import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.application.services.IProductService;
import ca.ulaval.glo2003.entities.Product;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;

@Path("/products")
public class ProductResource {
  private final String SELLER_HEADER_KEY = "X-Seller-Id";
  private IProductService productService;

  @Inject
  public ProductResource(IProductService productService) {
    this.productService = productService;
  }

  @POST
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public Response createProduct(
      @HeaderParam(SELLER_HEADER_KEY) String sellerId,
      @Valid CreateProductRequest createProductRequest,
      @Context UriInfo uriInfo) {
    ProductDto dto =
        ProductAssembler.createProductDtoFromProductRequest(createProductRequest, sellerId);
    Product product = productService.createProduct(dto, sellerId);
    URI location = uriInfo.getAbsolutePathBuilder().path(product.getId()).build();
    return Response.created(location).build();
  }
}
