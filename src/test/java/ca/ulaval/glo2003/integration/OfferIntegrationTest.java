package ca.ulaval.glo2003.integration;

import static org.assertj.core.api.Assertions.assertThat;

import ca.ulaval.glo2003.api.exceptionmappers.OfferExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.ProductExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.SellerExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.requests.RequestDeserializationExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.requests.RequestValidationExceptionMapper;
import ca.ulaval.glo2003.api.requests.AcceptOfferRequest;
import ca.ulaval.glo2003.api.requests.CreateOfferRequest;
import ca.ulaval.glo2003.api.resources.ProductResource;
import ca.ulaval.glo2003.api.responses.ApiErrorResponse;
import ca.ulaval.glo2003.application.services.FavoriteServiceImpl;
import ca.ulaval.glo2003.application.services.OfferServiceImpl;
import ca.ulaval.glo2003.application.services.ProductServiceImpl;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.BuyerOfferOnProductAlreadyExistsException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.InvalidMessageLengthException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.InvalidOfferAmountException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.NoOfferOnProductByBuyerException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductAlreadySoldException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductNotFoundException;
import ca.ulaval.glo2003.entities.exceptions.sellerexceptions.InvalidSellerAgeException;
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

public class OfferIntegrationTest extends JerseyTest {

  private ProductServiceImpl productServiceMock = Mockito.mock(ProductServiceImpl.class);
  private OfferServiceImpl offerServiceMock = Mockito.mock(OfferServiceImpl.class);
  private FavoriteServiceImpl favoriteServiceMock = Mockito.mock(FavoriteServiceImpl.class);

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
        .register(OfferExceptionMapper.class)
        .register(ProductExceptionMapper.class)
        .register(SellerExceptionMapper.class);
  }

  @Test
  void givenValidRequest_whenCreatingOffer_thenReturn201() {
    CreateOfferRequest request = new CreateOfferRequest();
    request.message =
        "I can pay today and pick this product up immediately after your confirmation.";
    request.amount = 150.0;

    Offer fakeOffer =
        new Offer(
            "product-123",
            "buyer-username",
            "I can pay today and pick this product up immediately after your confirmation.",
            150.0);

    Mockito.when(offerServiceMock.createOffer(Mockito.any())).thenReturn(fakeOffer);

    Response response =
        target("products")
            .path("product-123")
            .path("offers")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Buyer-Username", "buyer-username")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(201);
    Mockito.verify(offerServiceMock).createOffer(Mockito.any());
  }

  @Test
  void givenMissingBuyerUsernameHeader_whenCreatingOffer_thenReturn400() {
    CreateOfferRequest request = new CreateOfferRequest();
    request.message =
        "I can pay today and pick this product up immediately after your confirmation.";
    request.amount = 150.0;

    Response response =
        target("products")
            .path("product-123")
            .path("offers")
            .request(MediaType.APPLICATION_JSON)
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("MISSING_PARAMETER");
  }

  @Test
  void givenMissingMessage_whenCreatingOffer_thenReturn400() {
    CreateOfferRequest request = new CreateOfferRequest();
    request.amount = 150.0;

    Response response =
        target("products")
            .path("product-123")
            .path("offers")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Buyer-Username", "buyer-username")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("MISSING_PARAMETER");
  }

  @Test
  void givenEmptyMessage_whenCreatingOffer_thenReturn400() {
    CreateOfferRequest request = new CreateOfferRequest();
    request.message = "";
    request.amount = 150.0;

    Response response =
        target("products")
            .path("product-123")
            .path("offers")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Buyer-Username", "buyer-username")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("INVALID_PARAMETER");
  }

  @Test
  void givenMissingAmount_whenCreatingOffer_thenReturn400() {
    CreateOfferRequest request = new CreateOfferRequest();
    request.message =
        "I can pay today and pick this product up immediately after your confirmation.";

    Response response =
        target("products")
            .path("product-123")
            .path("offers")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Buyer-Username", "buyer-username")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("MISSING_PARAMETER");
  }

  @Test
  void givenInvalidAmount_whenCreatingOffer_thenReturn400() {
    CreateOfferRequest request = new CreateOfferRequest();
    request.message =
        "I can pay today and pick this product up immediately after your confirmation.";
    request.amount = 90.0;

    Mockito.when(offerServiceMock.createOffer(Mockito.any()))
        .thenThrow(
            new InvalidOfferAmountException("Offer amount must be greater than product price"));

    Response response =
        target("products")
            .path("product-123")
            .path("offers")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Buyer-Username", "buyer-username")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("INVALID_PARAMETER");
  }

  @Test
  void givenInvalidMessageLength_whenCreatingOffer_thenReturn400() {
    CreateOfferRequest request = new CreateOfferRequest();
    request.message = "short message";
    request.amount = 150.0;

    Mockito.when(offerServiceMock.createOffer(Mockito.any()))
        .thenThrow(
            new InvalidMessageLengthException("Message must be at least 50 characters long"));

    Response response =
        target("products")
            .path("product-123")
            .path("offers")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Buyer-Username", "buyer-username")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("INVALID_PARAMETER");
  }

  @Test
  void givenAlreadyExistingOfferForBuyer_whenCreatingOffer_thenReturn409() {
    CreateOfferRequest request = new CreateOfferRequest();
    request.message =
        "I can pay today and pick this product up immediately after your confirmation.";
    request.amount = 150.0;

    Mockito.when(offerServiceMock.createOffer(Mockito.any()))
        .thenThrow(
            new BuyerOfferOnProductAlreadyExistsException(
                "Buyer already has an offer for this product"));

    Response response =
        target("products")
            .path("product-123")
            .path("offers")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Buyer-Username", "buyer-username")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(409);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("ALREADY_EXISTS");
  }

  @Test
  void givenNonExistingProduct_whenCreatingOffer_thenReturn404() {
    CreateOfferRequest request = new CreateOfferRequest();
    request.message =
        "I can pay today and pick this product up immediately after your confirmation.";
    request.amount = 150.0;

    Mockito.when(offerServiceMock.createOffer(Mockito.any()))
        .thenThrow(new ProductNotFoundException("Product not found"));

    Response response =
        target("products")
            .path("unknown-product")
            .path("offers")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Buyer-Username", "buyer-username")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(404);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("NOT_FOUND");
  }

  @Test
  void givenSoldProduct_whenCreatingOffer_thenReturn409() {
    CreateOfferRequest request = new CreateOfferRequest();
    request.message =
        "I can pay today and pick this product up immediately after your confirmation.";
    request.amount = 150.0;

    Mockito.when(offerServiceMock.createOffer(Mockito.any()))
        .thenThrow(new ProductAlreadySoldException("Product is already sold"));

    Response response =
        target("products")
            .path("product-123")
            .path("offers")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Buyer-Username", "buyer-username")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(409);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("NOT_PERMITTED");
  }

  @Test
  void givenValidRequest_whenAcceptingOffer_thenReturn200() {
    AcceptOfferRequest request = new AcceptOfferRequest();
    request.username = "buyer-username";

    Response response =
        target("products")
            .path("product-123")
            .path("sell")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(200);
    Mockito.verify(offerServiceMock).acceptOffer("seller-123", "product-123", "buyer-username");
  }

  @Test
  void givenMissingUsername_whenAcceptingOffer_thenReturn400() {
    AcceptOfferRequest request = new AcceptOfferRequest();

    Response response =
        target("products")
            .path("product-123")
            .path("sell")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("MISSING_PARAMETER");
  }

  @Test
  void givenEmptyUsername_whenAcceptingOffer_thenReturn400() {
    AcceptOfferRequest request = new AcceptOfferRequest();
    request.username = "";

    Response response =
        target("products")
            .path("product-123")
            .path("sell")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("INVALID_PARAMETER");
  }

  @Test
  void givenNonExistingSeller_whenAcceptingOffer_thenReturn404() {
    AcceptOfferRequest request = new AcceptOfferRequest();
    request.username = "buyer-username";

    Mockito.doThrow(new SellerNotFoundException("Seller not found"))
        .when(offerServiceMock)
        .acceptOffer(Mockito.anyString(), Mockito.anyString(), Mockito.anyString());

    Response response =
        target("products")
            .path("product-123")
            .path("sell")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "unknown-seller")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(404);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("NOT_FOUND");
  }

  @Test
  void givenNonExistingProduct_whenAcceptingOffer_thenReturn404() {
    AcceptOfferRequest request = new AcceptOfferRequest();
    request.username = "buyer-username";

    Mockito.doThrow(new ProductNotFoundException("Product not found"))
        .when(offerServiceMock)
        .acceptOffer(Mockito.anyString(), Mockito.anyString(), Mockito.anyString());

    Response response =
        target("products")
            .path("unknown-product")
            .path("sell")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(404);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("NOT_FOUND");
  }

  @Test
  void givenUnknownBuyerOffer_whenAcceptingOffer_thenReturn404() {
    AcceptOfferRequest request = new AcceptOfferRequest();
    request.username = "unknown-buyer";

    Mockito.doThrow(new NoOfferOnProductByBuyerException("No offer by buyer"))
        .when(offerServiceMock)
        .acceptOffer(Mockito.anyString(), Mockito.anyString(), Mockito.anyString());

    Response response =
        target("products")
            .path("product-123")
            .path("sell")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(404);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("NOT_FOUND");
  }

  @Test
  void givenSoldProduct_whenAcceptingOffer_thenReturn409() {
    AcceptOfferRequest request = new AcceptOfferRequest();
    request.username = "buyer-username";

    Mockito.doThrow(new ProductAlreadySoldException("Product already sold"))
        .when(offerServiceMock)
        .acceptOffer(Mockito.anyString(), Mockito.anyString(), Mockito.anyString());

    Response response =
        target("products")
            .path("product-123")
            .path("sell")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(409);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("NOT_PERMITTED");
  }

  @Test
  void givenInvalidSellerAge_whenAcceptingOffer_thenReturn400() {
    AcceptOfferRequest request = new AcceptOfferRequest();
    request.username = "buyer-username";

    Mockito.doThrow(new InvalidSellerAgeException("Seller must be 18 or older"))
        .when(offerServiceMock)
        .acceptOffer(Mockito.anyString(), Mockito.anyString(), Mockito.anyString());

    Response response =
        target("products")
            .path("product-123")
            .path("sell")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Seller-Id", "seller-123")
            .post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("INVALID_PARAMETER");
  }
}
