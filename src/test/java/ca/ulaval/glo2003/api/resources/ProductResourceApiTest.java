package ca.ulaval.glo2003.api.resources;

import static org.assertj.core.api.Assertions.assertThat;

import ca.ulaval.glo2003.api.requests.CreateProductRequest;
import ca.ulaval.glo2003.api.responses.ConstraintViolationExceptionMapper;
import ca.ulaval.glo2003.api.responses.InvalidProductPriceExceptionMapper;
import ca.ulaval.glo2003.api.responses.JasonMappingCategoryExceptionMapper;
import ca.ulaval.glo2003.api.responses.SellerNotFoundExceptionMapper;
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

public class ProductResourceApiTest extends JerseyTest {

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
        .register(ConstraintViolationExceptionMapper.class)
        .register(InvalidProductPriceExceptionMapper.class)
        .register(JasonMappingCategoryExceptionMapper.class)
        .register(SellerNotFoundExceptionMapper.class);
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
  }

  @Test
  void givenInvalidCategory_whenCreatingProduct_thenReturn400() {
    String invalidCategoryJson =
        "{\"title\":\"Phone\",\"description\":\"New phone\","
            + "\"suggestedPrice\":299.99,\"category\":\"FOODD\"}";

    Response response =
        target("products")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(invalidCategoryJson));

    assertThat(response.getStatus()).isEqualTo(400);
    Mockito.verifyNoInteractions(productServiceMock);
  }
}
