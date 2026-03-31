package ca.ulaval.glo2003.api.resources;

import ca.ulaval.glo2003.api.assemblers.ProductAssembler;
import ca.ulaval.glo2003.api.mappers.ProductFilterMapper;
import ca.ulaval.glo2003.api.requests.CreateProductRequest;
import ca.ulaval.glo2003.api.responses.ProductWithDetailsResponse;
import ca.ulaval.glo2003.api.responses.ProductsResponse;
import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.application.dtos.ProductFilterDto;
import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;
import ca.ulaval.glo2003.application.services.ProductServiceImpl;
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
  private final ProductFilterMapper filterMapper = new ProductFilterMapper();
  private ProductServiceImpl productService;

  @Inject
  public ProductResource(ProductServiceImpl productService) {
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

  @GET
  @Produces(MediaType.APPLICATION_JSON)
  public Response getProducts(
      @QueryParam("sellerId") String sellerId,
      @QueryParam("title") String title,
      @QueryParam("category") String category,
      @QueryParam("minPrice") String minPrice,
      @QueryParam("maxPrice") String maxPrice) {
    ProductFilterDto filter =
        filterMapper.fromQueryParams(sellerId, title, category, minPrice, maxPrice);
    java.util.List<ProductSummaryDto> products = productService.getProducts(filter);
    ProductsResponse response = ProductsResponse.from(products);
    return Response.ok(response).build();
  }

  @GET
  @Path("{productId}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response getProduct(@PathParam("productId") String productId) {

    System.out.println(">>> getProduct called with id: " + productId);

    ProductSummaryDto product = productService.getProduct(productId);
    ProductWithDetailsResponse response = ProductWithDetailsResponse.from(product);
    return Response.ok(response).build();
  }
}
