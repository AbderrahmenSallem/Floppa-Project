package ca.ulaval.glo2003.integration;

import static org.assertj.core.api.Assertions.assertThat;

import ca.ulaval.glo2003.api.exceptionmappers.FavoriteExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.ProductExceptionMapper;
import ca.ulaval.glo2003.api.resources.BuyerResource;
import ca.ulaval.glo2003.api.resources.ProductResource;
import ca.ulaval.glo2003.api.responses.ApiErrorResponse;
import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;
import ca.ulaval.glo2003.application.services.FavoriteServiceImpl;
import ca.ulaval.glo2003.application.services.OfferServiceImpl;
import ca.ulaval.glo2003.application.services.ProductServiceImpl;
import ca.ulaval.glo2003.entities.ProductCategory;
import ca.ulaval.glo2003.entities.exceptions.favoriteexceptions.ProductAlreadyInFavoritesException;
import ca.ulaval.glo2003.entities.exceptions.favoriteexceptions.ProductNotInFavoritesException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductNotFoundException;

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

public class FavoriteIntegrationTest extends JerseyTest {

  private final FavoriteServiceImpl favoriteServiceMock = Mockito.mock(FavoriteServiceImpl.class);
  private final ProductServiceImpl productServiceMock = Mockito.mock(ProductServiceImpl.class);
  private final OfferServiceImpl offerServiceMock = Mockito.mock(OfferServiceImpl.class);
  private final ObjectMapper objectMapper = new ObjectMapper();

  @Override
  protected Application configure() {
    return new ResourceConfig(ProductResource.class, BuyerResource.class)
        .register(
            new AbstractBinder() {
              @Override
              protected void configure() {
                bind(productServiceMock).to(ProductServiceImpl.class);
                bind(offerServiceMock).to(OfferServiceImpl.class);
                bind(favoriteServiceMock).to(FavoriteServiceImpl.class);
              }
            })
        .register(ProductExceptionMapper.class)
        .register(FavoriteExceptionMapper.class);
  }

  @Test
  void givenValidRequest_whenAddingFavorite_thenReturn201() {
    Response response =
        target("products/product-1/favorites")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Buyer-Username", "alice")
            .post(null);

    assertThat(response.getStatus()).isEqualTo(201);
    Mockito.verify(favoriteServiceMock).addFavorite("alice", "product-1");
  }

  @Test
  void givenProductNotFound_whenAddingFavorite_thenReturn404() {
    Mockito.doThrow(new ProductNotFoundException("not found"))
        .when(favoriteServiceMock)
        .addFavorite("alice", "missing");

    Response response =
        target("products/missing/favorites")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Buyer-Username", "alice")
            .post(null);

    assertThat(response.getStatus()).isEqualTo(404);
    ApiErrorResponse error = response.readEntity(ApiErrorResponse.class);
    assertThat(error.error()).isEqualTo("NOT_FOUND");
  }

  @Test
  void givenProductAlreadyInFavorites_whenAddingFavorite_thenReturn409() {
    Mockito.doThrow(new ProductAlreadyInFavoritesException("already exists"))
        .when(favoriteServiceMock)
        .addFavorite("alice", "product-1");

    Response response =
        target("products/product-1/favorites")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Buyer-Username", "alice")
            .post(null);

    assertThat(response.getStatus()).isEqualTo(409);
    ApiErrorResponse error = response.readEntity(ApiErrorResponse.class);
    assertThat(error.error()).isEqualTo("ALREADY_EXISTS");
  }

  @Test
  void givenValidRequest_whenRemovingFavorite_thenReturn204() {
    Response response =
        target("products/product-1/favorites")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Buyer-Username", "alice")
            .delete();

    assertThat(response.getStatus()).isEqualTo(204);
    Mockito.verify(favoriteServiceMock).removeFavorite("alice", "product-1");
  }

  @Test
  void givenProductNotFound_whenRemovingFavorite_thenReturn404() {
    Mockito.doThrow(new ProductNotFoundException("not found"))
        .when(favoriteServiceMock)
        .removeFavorite("alice", "missing");

    Response response =
        target("products/missing/favorites")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Buyer-Username", "alice")
            .delete();

    assertThat(response.getStatus()).isEqualTo(404);
    ApiErrorResponse error = response.readEntity(ApiErrorResponse.class);
    assertThat(error.error()).isEqualTo("NOT_FOUND");
  }

  @Test
  void givenProductNotInFavorites_whenRemovingFavorite_thenReturn404() {
    Mockito.doThrow(new ProductNotInFavoritesException("not in favorites"))
        .when(favoriteServiceMock)
        .removeFavorite("alice", "product-1");

    Response response =
        target("products/product-1/favorites")
            .request(MediaType.APPLICATION_JSON)
            .header("X-Buyer-Username", "alice")
            .delete();

    assertThat(response.getStatus()).isEqualTo(404);
    ApiErrorResponse error = response.readEntity(ApiErrorResponse.class);
    assertThat(error.error()).isEqualTo("NOT_FOUND");
  }

  @Test
  void givenBuyerWithFavorites_whenGettingFavorites_thenReturn200WithProducts() throws Exception {
    ProductSummaryDto dto = new ProductSummaryDto();
    dto.id = "product-1";
    dto.createdAt = "2024-01-01T00:00:00Z";
    dto.title = "Nice Phone";
    dto.description = "A great phone";
    dto.suggestedPrice = 299.99;
    dto.category = ProductCategory.ELECTRONICS;
    dto.sellerId = "seller-1";
    dto.sellerName = "John";
    dto.offersCount = 0;
    dto.avgOfferAmount = null;
    dto.sold = false;

    Mockito.when(favoriteServiceMock.getFavorites("alice")).thenReturn(List.of(dto));

    Response response = target("buyers/alice/favorites").request(MediaType.APPLICATION_JSON).get();

    assertThat(response.getStatus()).isEqualTo(200);
    String payload = response.readEntity(String.class);
    Map<?, ?> body = objectMapper.readValue(payload, Map.class);
    List<?> products = (List<?>) body.get("products");
    assertThat(products).hasSize(1);
    Map<?, ?> product = (Map<?, ?>) products.get(0);
    assertThat(product.get("id")).isEqualTo("product-1");
    assertThat(product.get("title")).isEqualTo("Nice Phone");
  }

  @Test
  void givenBuyerWithNoFavorites_whenGettingFavorites_thenReturn200WithEmptyList()
      throws Exception {
    Mockito.when(favoriteServiceMock.getFavorites("alice")).thenReturn(List.of());

    Response response = target("buyers/alice/favorites").request(MediaType.APPLICATION_JSON).get();

    assertThat(response.getStatus()).isEqualTo(200);
    String payload = response.readEntity(String.class);
    Map<?, ?> body = objectMapper.readValue(payload, Map.class);
    List<?> products = (List<?>) body.get("products");
    assertThat(products).isEmpty();
  }
}
