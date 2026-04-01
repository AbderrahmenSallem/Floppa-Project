package ca.ulaval.glo2003.infrastructure.repositories.inmemory;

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
    String buyer = "buyer-1";
    String productId = "product-1";
    Offer offer =
        new Offer(
            productId,
            buyer,
            "I can pay this amount today and pick up the product right away in person.",
            200.0);

    repository.createOffer(offer);
    assertThat(repository.offerFromBuyerForPorductIdExists(buyer, productId)).isTrue();
  }

  @Test
  void givenNonExistingBuyer_whenCheckingOfferExists_thenReturnFalse() {
    String unknownBuyer = "unknown-buyer";
    boolean result = repository.offerFromBuyerForPorductIdExists(unknownBuyer, "product-1");
    assertThat(result).isFalse();
  }

  @Test
  void givenBuyerOfferForDifferentProduct_whenCheckingOfferExistsForProduct_thenReturnFalse() {
    String buyer = "buyer-1";
    Offer offer =
        new Offer(
            "product-1",
            buyer,
            "I can pay this amount today and pick up the product right away in person.",
            200.0);

    repository.createOffer(offer);
    boolean result = repository.offerFromBuyerForPorductIdExists(buyer, "product-2");
    assertThat(result).isFalse();
  }

  @Test
  void givenOffersFromDifferentBuyers_whenCheckingOfferExists_thenOnlyMatchingBuyerReturnsTrue() {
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

    repository.createOffer(buyerOneOffer);
    repository.createOffer(buyerTwoOffer);
    assertThat(repository.offerFromBuyerForPorductIdExists("buyer-1", productId)).isTrue();
    assertThat(repository.offerFromBuyerForPorductIdExists("buyer-2", productId)).isTrue();
    assertThat(repository.offerFromBuyerForPorductIdExists("buyer-3", productId)).isFalse();
  }

  @Test
  void givenOffersForSameProduct_whenGettingOffersByProductId_thenAllMatchingOffersAreReturned() {
    String productId = "product-1";
    Offer offer1 =
        new Offer(
            productId,
            "buyer-1",
            "I can pay this amount today and pick up the product right away in person.",
            200.0);
    Offer offer2 =
        new Offer(
            productId,
            "buyer-2",
            "I can pay this amount today and pick up the product right away in person.",
            250.0);

    repository.createOffer(offer1);
    repository.createOffer(offer2);

    assertThat(repository.getOffersByProductId(productId)).containsExactly(offer1, offer2);
  }

  @Test
  void
      givenOffersForDifferentProducts_whenGettingOffersByProductId_thenOnlyMatchingProductOffersAreReturned() {
    Offer matchingOffer =
        new Offer(
            "product-1",
            "buyer-1",
            "I can pay this amount today and pick up the product right away in person.",
            200.0);
    Offer otherOffer =
        new Offer(
            "product-2",
            "buyer-2",
            "I can pay this amount today and pick up the product right away in person.",
            250.0);

    repository.createOffer(matchingOffer);
    repository.createOffer(otherOffer);

    assertThat(repository.getOffersByProductId("product-1")).containsExactly(matchingOffer);
  }

  @Test
  void givenNoOfferForProduct_whenGettingOffersByProductId_thenEmptyListIsReturned() {
    Offer offer =
        new Offer(
            "product-2",
            "buyer-1",
            "I can pay this amount today and pick up the product right away in person.",
            200.0);

    repository.createOffer(offer);

    assertThat(repository.getOffersByProductId("product-1")).isEmpty();
  }

  @Test
  void givenExistingOfferForBuyerAndProduct_whenAcceptingOffer_thenOfferWinnerIsTrue() {
    String buyer = "buyer-1";
    String productId = "product-1";
    Offer offer =
        new Offer(
            productId,
            buyer,
            "I can pay this amount today and pick up the product right away in person.",
            200.0);

    repository.createOffer(offer);

    repository.acceptOfferForProduct(buyer, productId);

    assertThat(offer.getWinner()).isTrue();
  }

  @Test
  void givenMultipleOffersForBuyer_whenAcceptingOneProduct_thenOnlyMatchingOfferBecomesWinner() {
    String buyer = "buyer-1";
    Offer selectedOffer =
        new Offer(
            "product-1",
            buyer,
            "I can pay this amount today and pick up the product right away in person.",
            200.0);
    Offer otherOffer =
        new Offer(
            "product-2",
            buyer,
            "I can pay this amount today and pick up the product right away in person.",
            250.0);

    repository.createOffer(selectedOffer);
    repository.createOffer(otherOffer);

    repository.acceptOfferForProduct(buyer, "product-1");

    assertThat(selectedOffer.getWinner()).isTrue();
    assertThat(otherOffer.getWinner()).isFalse();
  }
}
