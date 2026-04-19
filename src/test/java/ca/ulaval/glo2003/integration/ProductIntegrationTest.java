package ca.ulaval.glo2003.integration;

import static org.assertj.core.api.Assertions.assertThat;

import ca.ulaval.glo2003.api.exceptionmappers.ProductExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.SellerExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.requests.InvalidQueryParameterExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.requests.RequestDeserializationExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.requests.RequestValidationExceptionMapper;
import ca.ulaval.glo2003.api.requests.CreateProductRequest;
import ca.ulaval.glo2003.api.resources.ProductResource;
import ca.ulaval.glo2003.api.responses.ApiErrorResponse;
import ca.ulaval.glo2003.application.dtos.OfferHistoryItemDto;
import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;
import ca.ulaval.glo2003.application.services.FavoriteServiceImpl;
import ca.ulaval.glo2003.application.services.OfferServiceImpl;
import ca.ulaval.glo2003.application.services.ProductServiceImpl;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.InvalidProductPriceException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductNotFoundException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductNotOwnedBySellerException;
import ca.ulaval.glo2003.entities.exceptions.sellerexceptions.SellerNotFoundException;

import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import org.glassfish.jersey.internal.inject.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ProductIntegrationTest extends JerseyTest {

  private ProductServiceImpl productServiceMock = Mockito.mock(ProductServiceImpl.class);
  private OfferServiceImpl offerServiceMock = Mockito.mock(OfferServiceImpl.class);
  private FavoriteServiceImpl favoriteServiceMock = Mockito.mock(FavoriteServiceImpl.class);
  private final ObjectMapper objectMapper = new ObjectMapper();

  @Override
  protected Application configure() {
    return new ResourceConfig(ProductResource.class)
        .register(
            new AbstractBinder() {
              @Override
              protected void configure() {
                bind(productServiceMock).to(ProductServiceImpl.class);
                bind(offerServiceMock).to(OfferServiceImpl.class);
                bind(favoriteServiceMock).to(FavoriteServiceImpl.class);
              }
            })
        .register(RequestValidationExceptionMapper.class)
        .register(RequestDeserializationExceptionMapper.class)
        .register(InvalidQueryParameterExceptionMapper.class)
        .register(ProductExceptionMapper.class)
        .register(SellerExceptionMapper.class);
  }

  @Test
  void givenValidRequest_whenCreatingProduct_thenReturn201() {
    // Arrange
    CreateProductRequest request = new CreateProductRequest();
    request.title = "Phone";
    request.description = "New phone";
    request.suggestedPrice = 299.99;
    request.category = ProductCategory.ELECTRONICS;

    Product fakeProduct =
        new Product(
            request.title,
            request.description,
            request.suggestedPrice,
            request.category,
            "111",
            "seller-123");

    Mockito.when(productServiceMock.createProduct(Mockito.any(), Mockito.anyString()))
        .thenReturn(fakeProduct);

    // Act
    Response response =
        target("products")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(request));

    // Assert
    assertThat(response.getStatus()).isEqualTo(201);
    assertThat(response.getHeaderString("Location")).isNotNull();
    Mockito.verify(productServiceMock).createProduct(Mockito.any(), Mockito.anyString());
  }

  @Test
  void givenMissingTitle_whenCreatingProduct_thenReturn400() {
    CreateProductRequest request = new CreateProductRequest();
    request.description = "New phone";
    request.suggestedPrice = 299.99;
    request.category = ProductCategory.ELECTRONICS;

    Response response =
        target("products")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("MISSING_PARAMETER");
  }

  @Test
  void givenMissingDescription_whenCreatingProduct_thenReturn400() {
    CreateProductRequest request = new CreateProductRequest();
    request.title = "Phone";
    request.suggestedPrice = 299.99;
    request.category = ProductCategory.ELECTRONICS;

    Response response =
        target("products")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("MISSING_PARAMETER");
  }

  @Test
  void givenMissingSuggestedPrice_whenCreatingProduct_thenReturn400() {
    CreateProductRequest request = new CreateProductRequest();
    request.title = "Phone";
    request.description = "New phone";
    request.category = ProductCategory.ELECTRONICS;

    Response response =
        target("products")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("MISSING_PARAMETER");
  }

  @Test
  void givenMissingCategory_whenCreatingProduct_thenReturn400() {
    CreateProductRequest request = new CreateProductRequest();
    request.title = "Phone";
    request.description = "New phone";
    request.suggestedPrice = 299.99;

    Response response =
        target("products")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("MISSING_PARAMETER");
  }

  @Test
  void givenInvalidProductPrice_whenCreatingProduct_thenReturn400() {
    CreateProductRequest request = new CreateProductRequest();
    request.title = "Phone";
    request.description = "New phone";
    request.suggestedPrice = 0.5;
    request.category = ProductCategory.ELECTRONICS;

    Mockito.when(productServiceMock.createProduct(Mockito.any(), Mockito.anyString()))
        .thenThrow(new InvalidProductPriceException("Price must be at least 1"));

    Response response =
        target("products")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("INVALID_PARAMETER");
  }

  @Test
  void givenNonExistingSeller_whenCreatingProduct_thenReturn404() {
    CreateProductRequest request = new CreateProductRequest();
    request.title = "Phone";
    request.description = "New phone";
    request.suggestedPrice = 299.99;
    request.category = ProductCategory.ELECTRONICS;

    Mockito.when(productServiceMock.createProduct(Mockito.any(), Mockito.anyString()))
        .thenThrow(new SellerNotFoundException("Seller with id seller-123 not found"));

    Response response =
        target("products")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(404);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("NOT_FOUND");
  }

  @Test
  void givenInvalidCategory_whenCreatingProduct_thenReturn400() {
    Map<String, Object> invalidCategoryPayload =
        Map.of(
            "title", "Phone",
            "description", "New phone",
            "suggestedPrice", 299.99,
            "category", "FOODD");

    Response response =
        target("products")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(invalidCategoryPayload));

    assertThat(response.getStatus()).isEqualTo(400);
    Mockito.verifyNoInteractions(productServiceMock);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("INVALID_PARAMETER");
  }

  @Test
  void givenCaseInsensitiveCategory_whenCreatingProduct_thenReturn201() {
    // Arrange
    Map<String, Object> request =
        Map.of(
            "title", "Phone",
            "description", "New phone",
            "suggestedPrice", 299.99,
            "category", "beauty");

    Product fakeProduct =
        new Product(
            (String) request.get("title"),
            (String) request.get("description"),
            (Double) request.get("suggestedPrice"),
            ProductCategory.BEAUTY,
            "111",
            "seller-123");

    Mockito.when(productServiceMock.createProduct(Mockito.any(), Mockito.anyString()))
        .thenReturn(fakeProduct);

    // Act
    Response response =
        target("products")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(request));

    // Assert
    assertThat(response.getStatus()).isEqualTo(201);
    assertThat(response.getHeaderString("Location")).isNotNull();
    Mockito.verify(productServiceMock).createProduct(Mockito.any(), Mockito.eq("seller-123"));
  }

  @Test
  void givenEmptyTitle_whenCreatingProduct_thenReturn400() {
    CreateProductRequest request = new CreateProductRequest();
    request.title = "";
    request.description = "New phone";
    request.suggestedPrice = 299.99;
    request.category = ProductCategory.ELECTRONICS;

    Response response =
        target("products")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("INVALID_PARAMETER");
  }

  @Test
  void givenEmptyDescription_whenCreatingProduct_thenReturn400() {
    CreateProductRequest request = new CreateProductRequest();
    request.title = "Phone";
    request.description = "";
    request.suggestedPrice = 299.99;
    request.category = ProductCategory.ELECTRONICS;

    Response response =
        target("products")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("INVALID_PARAMETER");
  }

  @Test
  void givenProducts_whenGettingProducts_thenReturnProductsWithOffersAndSeller() throws Exception {
    ProductSummaryDto dto = new ProductSummaryDto();
    dto.id = "123";
    dto.createdAt = "2020-06-30T23:54:23.382Z";
    dto.title = "Nice hairbrush";
    dto.description = "Pink and all.";
    dto.suggestedPrice = 34.21;
    dto.category = ProductCategory.BEAUTY;
    dto.sellerId = "abc";
    dto.sellerName = "John Doe";
    dto.offersCount = 2;
    dto.avgOfferAmount = 36.43;
    dto.sold = false;

    Mockito.when(productServiceMock.getProducts(Mockito.any())).thenReturn(List.of(dto));

    Response response = target("products").request(MediaType.APPLICATION_JSON).get();

    assertThat(response.getStatus()).isEqualTo(200);
    String payload = response.readEntity(String.class);
    Map<?, ?> body = objectMapper.readValue(payload, Map.class);
    List<?> products = (List<?>) body.get("products");
    assertThat(products).hasSize(1);
    Map<?, ?> product = (Map<?, ?>) products.get(0);
    assertThat(product.get("id")).isEqualTo("123");
    assertThat(product.get("category")).isEqualTo("beauty");
    Map<?, ?> seller = (Map<?, ?>) product.get("seller");
    assertThat(seller.get("id")).isEqualTo("abc");
    assertThat(seller.get("name")).isEqualTo("John Doe");
    Map<?, ?> offers = (Map<?, ?>) product.get("offers");
    assertThat(offers.get("count")).isEqualTo(2);
    assertThat(offers.get("avgAmount")).isEqualTo(36.43);
    assertThat(product.get("saleStatus")).isEqualTo("ongoing");
  }

  @Test
  void givenProduct_whenGettingProductById_thenReturnProductWithOffersAndSeller() throws Exception {
    ProductSummaryDto dto = new ProductSummaryDto();
    dto.id = "123";
    dto.createdAt = "2020-06-30T23:54:23.382Z";
    dto.title = "Nice hairbrush";
    dto.description = "Pink and all.";
    dto.suggestedPrice = 34.21;
    dto.category = ProductCategory.BEAUTY;
    dto.sellerId = "abc";
    dto.sellerName = "John Doe";
    dto.offersCount = 2;
    dto.avgOfferAmount = 36.43;
    dto.sold = true;

    Mockito.when(productServiceMock.getProduct("123")).thenReturn(dto);

    Response response = target("products/123").request(MediaType.APPLICATION_JSON).get();

    assertThat(response.getStatus()).isEqualTo(200);
    String payload = response.readEntity(String.class);
    Map<?, ?> body = objectMapper.readValue(payload, Map.class);
    assertThat(body.get("id")).isEqualTo("123");
    assertThat(body.get("category")).isEqualTo("beauty");
    Map<?, ?> seller = (Map<?, ?>) body.get("seller");
    assertThat(seller.get("id")).isEqualTo("abc");
    assertThat(seller.get("name")).isEqualTo("John Doe");
    Map<?, ?> offers = (Map<?, ?>) body.get("offers");
    assertThat(offers.get("count")).isEqualTo(2);
    assertThat(offers.get("avgAmount")).isEqualTo(36.43);
    assertThat(body.get("saleStatus")).isEqualTo("sold");
  }

  @Test
  void givenInvalidMinPrice_whenGettingProducts_thenReturn400() {
    Response response =
        target("products").queryParam("minPrice", "abc").request(MediaType.APPLICATION_JSON).get();

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("INVALID_PARAMETER");
  }

  @Test
  void givenMinGreaterThanMax_whenGettingProducts_thenReturn400() {
    Response response =
        target("products")
            .queryParam("minPrice", "10")
            .queryParam("maxPrice", "5")
            .request(MediaType.APPLICATION_JSON)
            .get();

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.description()).isEqualTo("minPrice must be <= maxPrice");
  }

  @Test
  void givenUnknownProduct_whenGettingProductById_thenReturn404() {
    Mockito.when(productServiceMock.getProduct("missing"))
        .thenThrow(new ProductNotFoundException("Product not found"));

    Response response = target("products/missing").request(MediaType.APPLICATION_JSON).get();

    assertThat(response.getStatus()).isEqualTo(404);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("NOT_FOUND");
  }

  @Test
  void givenSellerOwnsProduct_whenGettingOfferHistory_thenReturn200WithOffers() throws Exception {
    OfferHistoryItemDto offer = new OfferHistoryItemDto();
    offer.buyer = "buyer1";
    offer.amount = 120.0;
    offer.message = "A message long enough for this offer";
    offer.createdAt = "2026-04-12T10:00:00Z";
    offer.status = "pending";

    Mockito.when(productServiceMock.getOfferHistory("seller-123", "product-123"))
        .thenReturn(List.of(offer));

    Response response =
        target("products/product-123/offers/history")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .get();

    assertThat(response.getStatus()).isEqualTo(200);
    String payload = response.readEntity(String.class);
    Map<?, ?> body = objectMapper.readValue(payload, Map.class);
    List<?> offers = (List<?>) body.get("offers");
    assertThat(offers).hasSize(1);
  }

  @Test
  void givenUnknownProduct_whenGettingOfferHistory_thenReturn404() {
    Mockito.when(productServiceMock.getOfferHistory(Mockito.any(), Mockito.any()))
        .thenThrow(new ProductNotFoundException("Product not found"));

    Response response =
        target("products/missing/offers/history")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .get();

    assertThat(response.getStatus()).isEqualTo(404);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("NOT_FOUND");
  }

  @Test
  void givenSellerDoesNotOwnProduct_whenGettingOfferHistory_thenReturn403() {
    Mockito.when(productServiceMock.getOfferHistory(Mockito.any(), Mockito.any()))
        .thenThrow(new ProductNotOwnedBySellerException("Seller does not own this product"));

    Response response =
        target("products/product-123/offers/history")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "other-seller")
            .get();

    assertThat(response.getStatus()).isEqualTo(403);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("NOT_PERMITTED");
  }
}
