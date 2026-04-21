package ca.ulaval.glo2003.integration;

import static org.assertj.core.api.Assertions.assertThat;

import ca.ulaval.glo2003.api.exceptionmappers.SellerExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.requests.RequestDeserializationExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.requests.RequestValidationExceptionMapper;
import ca.ulaval.glo2003.api.requests.CreateSellerRequest;
import ca.ulaval.glo2003.api.resources.SellerResource;
import ca.ulaval.glo2003.api.responses.ApiErrorResponse;
import ca.ulaval.glo2003.application.services.SellerServiceImpl;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.OfferRepository;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;
import ca.ulaval.glo2003.entities.ProductRepository;
import ca.ulaval.glo2003.entities.Seller;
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

import java.util.ArrayList;
import java.util.List;

public class SellerIntegrationTest extends JerseyTest {

  private SellerServiceImpl sellerServiceMock = Mockito.mock(SellerServiceImpl.class);
  private ProductRepository productRepositoryMock = Mockito.mock(ProductRepository.class);
  private OfferRepository offerRepositoryMock = Mockito.mock(OfferRepository.class);

  @Override
  protected Application configure() {
    return new ResourceConfig(SellerResource.class)
        .register(
            new AbstractBinder() {
              @Override
              protected void configure() {
                bind(sellerServiceMock).to(SellerServiceImpl.class);
                bind(productRepositoryMock).to(ProductRepository.class);
                bind(offerRepositoryMock).to(OfferRepository.class);
              }
            })
        .register(RequestValidationExceptionMapper.class)
        .register(RequestDeserializationExceptionMapper.class)
        .register(SellerExceptionMapper.class);
  }

  @Test
  void givenValidRequest_whenCreatingSeller_thenReturn201() {
    CreateSellerRequest request = new CreateSellerRequest();
    request.name = "Alice";
    request.birthdate = "2000-06-12";
    request.email = "alice@mail.com";
    request.phoneNumber = "1234567890";
    request.bio = "Hi";

    Seller fakeSeller =
        new Seller(
            request.name,
            request.birthdate,
            request.email,
            request.phoneNumber,
            request.bio,
            "111",
            "2000-06-12");

    Mockito.when(sellerServiceMock.createSeller(Mockito.any())).thenReturn(fakeSeller);

    Response response =
        target("sellers").request(MediaType.APPLICATION_JSON).post(Entity.json(request));
    assertThat(response.getStatus()).isEqualTo(201);
    assertThat(response.getHeaderString("Location")).isNotNull();
    Mockito.verify(sellerServiceMock).createSeller(Mockito.any());
  }

  @Test
  void givenEmptyBirthdate_whenCreatingSeller_thenReturn201() {
    CreateSellerRequest request = new CreateSellerRequest();
    request.name = "Alice";
    request.birthdate = "";
    request.email = "alice@mail.com";
    request.phoneNumber = "1234567890";
    request.bio = "Hi";

    Seller fakeSeller =
        new Seller(
            request.name,
            request.birthdate,
            request.email,
            request.phoneNumber,
            request.bio,
            "111",
            "2000-06-12");

    Mockito.when(sellerServiceMock.createSeller(Mockito.any())).thenReturn(fakeSeller);

    Response response =
        target("sellers").request(MediaType.APPLICATION_JSON).post(Entity.json(request));
    assertThat(response.getStatus()).isEqualTo(201);
    assertThat(response.getHeaderString("Location")).isNotNull();
    Mockito.verify(sellerServiceMock).createSeller(Mockito.any());
  }

  @Test
  void givenMissingName_whenCreatingSeller_thenReturn400() {
    CreateSellerRequest request = new CreateSellerRequest();
    request.birthdate = "2000-06-12";
    request.email = "alice@mail.com";
    request.phoneNumber = "1234567890";
    request.bio = "Hi";

    Response response =
        target("sellers").request(MediaType.APPLICATION_JSON).post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("MISSING_PARAMETER");
  }

  @Test
  void givenEmptyName_whenCreatingSeller_thenReturn400() {
    CreateSellerRequest request = new CreateSellerRequest();
    request.birthdate = "2000-06-12";
    request.email = "alice@mail.com";
    request.phoneNumber = "1234567890";
    request.bio = "Hi";
    request.name = "";

    Response response =
        target("sellers").request(MediaType.APPLICATION_JSON).post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("INVALID_PARAMETER");
  }

  @Test
  void givenMissingBirthdate_whenCreatingSeller_thenReturn400() {
    CreateSellerRequest request = new CreateSellerRequest();
    request.name = "Alice";
    request.email = "alice@mail.com";
    request.phoneNumber = "1234567890";
    request.bio = "Hi";

    Response response =
        target("sellers").request(MediaType.APPLICATION_JSON).post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("MISSING_PARAMETER");
  }

  @Test
  void givenMissingEmail_whenCreatingSeller_thenReturn400() {
    CreateSellerRequest request = new CreateSellerRequest();
    request.name = "Alice";
    request.birthdate = "2000-06-12";
    request.phoneNumber = "1234567890";
    request.bio = "Hi";

    Response response =
        target("sellers").request(MediaType.APPLICATION_JSON).post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("MISSING_PARAMETER");
  }

  @Test
  void givenMissingPhoneNumber_whenCreatingSeller_thenReturn400() {
    CreateSellerRequest request = new CreateSellerRequest();
    request.name = "Alice";
    request.birthdate = "2000-06-12";
    request.email = "alice@mail.com";
    request.bio = "Hi";

    Response response =
        target("sellers").request(MediaType.APPLICATION_JSON).post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("MISSING_PARAMETER");
  }

  @Test
  void givenMissingBio_whenCreatingSeller_thenReturn400() {
    CreateSellerRequest request = new CreateSellerRequest();
    request.name = "Alice";
    request.birthdate = "2000-06-12";
    request.email = "alice@mail.com";
    request.phoneNumber = "1234567890";

    Response response =
        target("sellers").request(MediaType.APPLICATION_JSON).post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("MISSING_PARAMETER");
  }

  @Test
  void givenValidSellerId_whenGettingSeller_thenReturn200() {
    String sellerId = "123";
    Seller fakeSeller =
        new Seller(
            "Alice", "2000-06-12", "alice@mail.com", "1234567890", "Hi", sellerId, "2000-06-12");

    Mockito.when(sellerServiceMock.getSeller(sellerId)).thenReturn(fakeSeller);
    Mockito.when(productRepositoryMock.getProducts(sellerId)).thenReturn(new ArrayList<>());

    Response response = target("sellers").path(sellerId).request(MediaType.APPLICATION_JSON).get();
    assertThat(response.getStatus()).isEqualTo(200);
    Mockito.verify(sellerServiceMock).getSeller(sellerId);
    Mockito.verify(productRepositoryMock).getProducts(sellerId);
  }

  @Test
  void givenSellerProductsWithOffers_whenGettingSeller_thenOffersDetailsAreReturned() {
    String sellerId = "123";
    String productId = "product-1";
    Seller fakeSeller =
        new Seller(
            "Alice", "2000-06-12", "alice@mail.com", "1234567890", "Hi", sellerId, "2000-06-12");
    Product product =
        new Product(
            "Nice hairbrush", "Pink and all.", 34.21, ProductCategory.BEAUTY, productId, sellerId);
    Offer offer1 =
        new Offer(
            productId,
            "johnny123",
            "Thank you for your listing and I can transfer today and pick up quickly if accepted.",
            34.22);
    Offer offer2 =
        new Offer(
            productId,
            "sammy456",
            "I like your item and can pay immediately with pickup at your preferred location.",
            34.24);
    product.setSold(true);
    offer2.setWinner(true);

    Mockito.when(sellerServiceMock.getSeller(sellerId)).thenReturn(fakeSeller);
    Mockito.when(productRepositoryMock.getProducts(sellerId)).thenReturn(List.of(product));
    Mockito.when(offerRepositoryMock.getOffersByProductId(productId))
        .thenReturn(List.of(offer1, offer2));

    Response response = target("sellers").path(sellerId).request(MediaType.APPLICATION_JSON).get();
    String body = response.readEntity(String.class);

    assertThat(response.getStatus()).isEqualTo(200);
    assertThat(body).contains("\"offers\"");
    assertThat(body).contains("\"count\":2");
    assertThat(body).contains("\"avgAmount\":34.230000000000004");
    assertThat(body).contains("\"minAmount\":34.22");
    assertThat(body).contains("\"maxAmount\":34.24");
    assertThat(body).contains("\"items\"");
    assertThat(body).contains("\"username\":\"johnny123\"");
    assertThat(body).contains("\"username\":\"sammy456\"");
    assertThat(body).contains("\"selectedOffer\":{\"username\":\"sammy456\",\"amount\":34.24}");
    assertThat(body).contains("\"saleStatus\":\"sold\"");
    Mockito.verify(offerRepositoryMock).getOffersByProductId(productId);
  }

  @Test
  void givenSellerProductWithoutOffers_whenGettingSeller_thenOfferStatsAreNullAndItemsIsEmpty() {
    String sellerId = "123";
    String productId = "product-1";
    Seller fakeSeller =
        new Seller(
            "Alice", "2000-06-12", "alice@mail.com", "1234567890", "Hi", sellerId, "2000-06-12");
    Product product =
        new Product(
            "Nice hairbrush", "Pink and all.", 34.21, ProductCategory.BEAUTY, productId, sellerId);

    Mockito.when(sellerServiceMock.getSeller(sellerId)).thenReturn(fakeSeller);
    Mockito.when(productRepositoryMock.getProducts(sellerId)).thenReturn(List.of(product));
    Mockito.when(offerRepositoryMock.getOffersByProductId(productId)).thenReturn(List.of());

    Response response = target("sellers").path(sellerId).request(MediaType.APPLICATION_JSON).get();
    String body = response.readEntity(String.class);

    assertThat(response.getStatus()).isEqualTo(200);
    assertThat(body).contains("\"offers\"");
    assertThat(body).contains("\"count\":0");
    assertThat(body).contains("\"avgAmount\":null");
    assertThat(body).contains("\"minAmount\":null");
    assertThat(body).contains("\"maxAmount\":null");
    assertThat(body).contains("\"items\":[]");
    assertThat(body).contains("\"selectedOffer\":null");
    assertThat(body).contains("\"saleStatus\":\"ongoing\"");
    Mockito.verify(offerRepositoryMock).getOffersByProductId(productId);
  }

  @Test
  void givenNonExistingSeller_whenGettingSeller_thenReturn404() {
    String sellerId = "nonexistent";
    Mockito.when(sellerServiceMock.getSeller(sellerId))
        .thenThrow(new SellerNotFoundException("Seller not found"));
    Response response = target("sellers").path(sellerId).request(MediaType.APPLICATION_JSON).get();
    assertThat(response.getStatus()).isEqualTo(404);
    Mockito.verify(sellerServiceMock).getSeller(sellerId);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("NOT_FOUND");
  }

  @Test
  void givenEmptyEmail_whenCreatingSeller_thenReturn400() {
    CreateSellerRequest request = new CreateSellerRequest();
    request.name = "Alice";
    request.birthdate = "2000-06-12";
    request.email = "";
    request.phoneNumber = "1234567890";
    request.bio = "Hi";

    Response response =
        target("sellers").request(MediaType.APPLICATION_JSON).post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("INVALID_PARAMETER");
  }

  @Test
  void givenEmptyPhoneNumber_whenCreatingSeller_thenReturn400() {
    CreateSellerRequest request = new CreateSellerRequest();
    request.name = "Alice";
    request.birthdate = "2000-06-12";
    request.email = "alice@mail.com";
    request.phoneNumber = "";
    request.bio = "Hi";

    Response response =
        target("sellers").request(MediaType.APPLICATION_JSON).post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("INVALID_PARAMETER");
  }

  @Test
  void givenEmptyBio_whenCreatingSeller_thenReturn400() {
    CreateSellerRequest request = new CreateSellerRequest();
    request.name = "Alice";
    request.birthdate = "2000-06-12";
    request.email = "alice@mail.com";
    request.phoneNumber = "1234567890";
    request.bio = "";

    Response response =
        target("sellers").request(MediaType.APPLICATION_JSON).post(Entity.json(request));

    assertThat(response.getStatus()).isEqualTo(400);
    ApiErrorResponse errorResponse = response.readEntity(ApiErrorResponse.class);
    assertThat(errorResponse.error()).isEqualTo("INVALID_PARAMETER");
  }
}
