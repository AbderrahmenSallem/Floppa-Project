package ca.ulaval.glo2003.infrastructure.repositories.inmemory;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class FavoriteRepositoryLocalTest {

  private static final String BUYER = "alice";
  private static final String PRODUCT_ID = "product-1";
  private static final String OTHER_PRODUCT_ID = "product-2";

  private FavoriteRepositoryLocal repository;

  @BeforeEach
  void setUp() {
    repository = new FavoriteRepositoryLocal();
  }

  @Test
  void givenNonExistentFavorite_whenCheckingIsFavorite_thenReturnFalse() {
    assertThat(repository.isFavorite(BUYER, PRODUCT_ID)).isFalse();
  }

  @Test
  void givenFavoriteAdded_whenCheckingIsFavorite_thenReturnTrue() {
    repository.addFavorite(BUYER, PRODUCT_ID);

    assertThat(repository.isFavorite(BUYER, PRODUCT_ID)).isTrue();
  }

  @Test
  void givenFavoriteAdded_whenRemoving_thenIsFavoriteReturnsFalse() {
    repository.addFavorite(BUYER, PRODUCT_ID);

    repository.removeFavorite(BUYER, PRODUCT_ID);

    assertThat(repository.isFavorite(BUYER, PRODUCT_ID)).isFalse();
  }

  @Test
  void givenMultipleFavorites_whenGettingFavoriteProductIds_thenReturnAll() {
    repository.addFavorite(BUYER, PRODUCT_ID);
    repository.addFavorite(BUYER, OTHER_PRODUCT_ID);

    List<String> ids = repository.getFavoriteProductIds(BUYER);

    assertThat(ids).containsExactlyInAnyOrder(PRODUCT_ID, OTHER_PRODUCT_ID);
  }

  @Test
  void givenBuyerWithNoFavorites_whenGettingFavoriteProductIds_thenReturnEmptyList() {
    List<String> ids = repository.getFavoriteProductIds(BUYER);

    assertThat(ids).isEmpty();
  }

  @Test
  void givenFavoriteForOneBuyer_whenCheckingForAnotherBuyer_thenReturnFalse() {
    repository.addFavorite(BUYER, PRODUCT_ID);

    assertThat(repository.isFavorite("other-buyer", PRODUCT_ID)).isFalse();
  }

  @Test
  void givenNoFavorites_whenRemovingNonExistentFavorite_thenNoExceptionThrown() {
    repository.removeFavorite(BUYER, PRODUCT_ID);

    assertThat(repository.isFavorite(BUYER, PRODUCT_ID)).isFalse();
  }
}
