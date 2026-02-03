package ca.ulaval.glo2003.integration;

import static org.assertj.core.api.Assertions.assertThat;

import ca.ulaval.glo2003.api.exceptionMappers.ProductExceptionMapper;
import ca.ulaval.glo2003.api.exceptionMappers.SellerExceptionMapper;
import ca.ulaval.glo2003.api.exceptionMappers.requests.RequestDeserializationExceptionMapper;
import ca.ulaval.glo2003.api.exceptionMappers.requests.RequestValidationExceptionMapper;
import ca.ulaval.glo2003.api.requests.CreateProductRequest;
import ca.ulaval.glo2003.api.resources.ProductResource;
import ca.ulaval.glo2003.api.responses.ApiErrorResponse;
import ca.ulaval.glo2003.application.services.IProductService;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.InvalidProductPriceException;
import ca.ulaval.glo2003.entities.exceptions.sellerExceptions.SellerNotFoundException;

import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import org.glassfish.jersey.internal.inject.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Map;

public class ProductIntegrationTest extends JerseyTest {

  private IProductService productServiceMock = Mockito.mock(IProductService.class);

  @Override
  protected Application configure() {
    return new ResourceConfig(ProductResource.class)
        .register(
            new AbstractBinder() {
              @Override
              protected void configure() {
                bind(productServiceMock).to(IProductService.class);
              }
            })
        .register(RequestValidationExceptionMapper.class)
        .register(RequestDeserializationExceptionMapper.class)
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
}
