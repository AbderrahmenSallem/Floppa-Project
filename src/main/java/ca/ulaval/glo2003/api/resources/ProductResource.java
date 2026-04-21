package ca.ulaval.glo2003.api.resources;

import ca.ulaval.glo2003.api.assemblers.OfferAssembler;
import ca.ulaval.glo2003.api.assemblers.ProductAssembler;
import ca.ulaval.glo2003.api.mappers.ProductFilterMapper;
import ca.ulaval.glo2003.api.requests.AcceptOfferRequest;
import ca.ulaval.glo2003.api.requests.CreateOfferRequest;
import ca.ulaval.glo2003.api.requests.CreateProductRequest;
import ca.ulaval.glo2003.api.responses.OffersHistoryResponse;
import ca.ulaval.glo2003.api.responses.ProductWithDetailsResponse;
import ca.ulaval.glo2003.api.responses.ProductsResponse;
import ca.ulaval.glo2003.application.dtos.OfferHistoryItemDto;
import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.application.dtos.ProductFilterDto;
import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;
import ca.ulaval.glo2003.application.services.FavoriteServiceImpl;
import ca.ulaval.glo2003.application.services.OfferServiceImpl;
import ca.ulaval.glo2003.application.services.ProductServiceImpl;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.Product;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;

@Path("/products")
public class ProductResource {

  private static final String SELLER_HEADER_KEY = "X-Seller-Id";
  private static final String BUYER_HEADER_KEY = "X-Buyer-Username";
  private final ProductFilterMapper filterMapper = new ProductFilterMapper();
  private ProductServiceImpl productService;
  private OfferServiceImpl offerService;
  private FavoriteServiceImpl favoriteService;

  @Inject
  public ProductResource(
      ProductServiceImpl productService,
      OfferServiceImpl offerService,
      FavoriteServiceImpl favoriteService) {
    this.productService = productService;
    this.offerService = offerService;
    this.favoriteService = favoriteService;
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
    Product product = ProductAssembler.createProductFromProductDto(dto);
    Product createdProduct = productService.createProduct(product, sellerId);
    URI location = uriInfo.getAbsolutePathBuilder().path(createdProduct.getId()).build();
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
    ProductSummaryDto product = productService.getProduct(productId);
    ProductWithDetailsResponse response = ProductWithDetailsResponse.from(product);
    return Response.ok(response).build();
  }

  @POST
  @Path("{productId}/offers")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public Response createOffer(
      @PathParam("productId") String productId,
      @HeaderParam(BUYER_HEADER_KEY) @NotBlank String buyer,
      @Valid CreateOfferRequest createOfferRequest,
      @Context UriInfo uriInfo) {
    Offer offer = OfferAssembler.createOfferFromRequest(createOfferRequest, buyer, productId);
    offerService.createOffer(offer);
    return Response.status(Response.Status.CREATED).build();
  }

  @GET
  @Path("{productId}/offers/history")
  @Produces(MediaType.APPLICATION_JSON)
  public Response getOfferHistory(
      @PathParam("productId") String productId, @HeaderParam(SELLER_HEADER_KEY) String sellerId) {
    java.util.List<OfferHistoryItemDto> history =
        productService.getOfferHistory(sellerId, productId);
    OffersHistoryResponse response = OffersHistoryResponse.from(productId, history);
    return Response.ok(response).build();
  }

  @POST
  @Path("{productId}/sell")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public Response acceptOffer(
      @PathParam("productId") String productId,
      @HeaderParam(SELLER_HEADER_KEY) String seller,
      @Valid AcceptOfferRequest acceptOfferRequest,
      @Context UriInfo uriInfo) {
    offerService.acceptOffer(seller, productId, acceptOfferRequest.username);
    return Response.ok().build();
  }

  @POST
  @Path("{productId}/favorites")
  @Produces(MediaType.APPLICATION_JSON)
  public Response addFavorite(
      @PathParam("productId") String productId,
      @HeaderParam(BUYER_HEADER_KEY) String buyerUsername) {
    favoriteService.addFavorite(buyerUsername, productId);
    return Response.status(Response.Status.CREATED).build();
  }

  @DELETE
  @Path("{productId}/favorites")
  @Produces(MediaType.APPLICATION_JSON)
  public Response removeFavorite(
      @PathParam("productId") String productId,
      @HeaderParam(BUYER_HEADER_KEY) String buyerUsername) {
    favoriteService.removeFavorite(buyerUsername, productId);
    return Response.noContent().build();
  }
}
