package ca.ulaval.glo2003.infrastructure.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import ca.ulaval.glo2003.entities.Offer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class OfferRepositoryLocalTest {

  private OfferRepositoryLocal repository;

  @BeforeEach
  void setUp() {
    repository = new OfferRepositoryLocal();
  }

  @Test
  void givenOffer_whenCreatingOffer_thenOfferExistsForBuyerAndProductReturnsTrue() {
    // Arrange
    String buyer = "buyer-1";
    String productId = "product-1";
    Offer offer =
        new Offer(
            productId,
            buyer,
            "I can pay this amount today and pick up the product right away in person.",
            200.0);

    // Act
    repository.createOffer(offer);

    // Assert
    assertThat(repository.offerFromBuyerForPorductIdExists(buyer, productId)).isTrue();
  }

  @Test
  void givenNonExistingBuyer_whenCheckingOfferExists_thenReturnFalse() {
    // Arrange
    String unknownBuyer = "unknown-buyer";

    // Act
    boolean result = repository.offerFromBuyerForPorductIdExists(unknownBuyer, "product-1");

    // Assert
    assertThat(result).isFalse();
  }

  @Test
  void givenBuyerOfferForDifferentProduct_whenCheckingOfferExistsForProduct_thenReturnFalse() {
    // Arrange
    String buyer = "buyer-1";
    Offer offer =
        new Offer(
            "product-1",
            buyer,
            "I can pay this amount today and pick up the product right away in person.",
            200.0);

    // Act
    repository.createOffer(offer);
    boolean result = repository.offerFromBuyerForPorductIdExists(buyer, "product-2");

    // Assert
    assertThat(result).isFalse();
  }

  @Test
  void givenOffersFromDifferentBuyers_whenCheckingOfferExists_thenOnlyMatchingBuyerReturnsTrue() {
    // Arrange
    String productId = "product-1";
    Offer buyerOneOffer =
        new Offer(
            productId,
            "buyer-1",
            "I can pay this amount today and pick up the product right away in person.",
            200.0);
    Offer buyerTwoOffer =
        new Offer(
            productId,
            "buyer-2",
            "I can pay this amount today and pick up the product right away in person.",
            250.0);

    // Act
    repository.createOffer(buyerOneOffer);
    repository.createOffer(buyerTwoOffer);

    // Assert
    assertThat(repository.offerFromBuyerForPorductIdExists("buyer-1", productId)).isTrue();
    assertThat(repository.offerFromBuyerForPorductIdExists("buyer-2", productId)).isTrue();
    assertThat(repository.offerFromBuyerForPorductIdExists("buyer-3", productId)).isFalse();
  }
}
