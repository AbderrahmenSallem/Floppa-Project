package ca.ulaval.glo2003.entities.factories;

import static com.google.common.truth.Truth.assertThat;

import ca.ulaval.glo2003.entities.Offer;

import org.junit.jupiter.api.Test;

class OfferFactoryTest {

  private static final String PRODUCT_ID = "product-id-123";
  private static final String BUYER = "buyer-username";
  private static final String MESSAGE =
      "I would like to buy this item today and can pick it up immediately.";
  private static final double AMOUNT = 1500.0;

  @Test
  void givenValidInputs_whenCreateOffer_thenProductIdIsSet() {
    Offer offer = OfferFactory.createOffer(PRODUCT_ID, BUYER, MESSAGE, AMOUNT);

    assertThat(offer.getProductId()).isEqualTo(PRODUCT_ID);
  }

  @Test
  void givenValidInputs_whenCreateOffer_thenBuyerIsSet() {
    Offer offer = OfferFactory.createOffer(PRODUCT_ID, BUYER, MESSAGE, AMOUNT);

    assertThat(offer.getBuyer()).isEqualTo(BUYER);
  }

  @Test
  void givenValidInputs_whenCreateOffer_thenMessageIsSet() {
    Offer offer = OfferFactory.createOffer(PRODUCT_ID, BUYER, MESSAGE, AMOUNT);

    assertThat(offer.getMessage()).isEqualTo(MESSAGE);
  }

  @Test
  void givenValidInputs_whenCreateOffer_thenAmountIsSet() {
    Offer offer = OfferFactory.createOffer(PRODUCT_ID, BUYER, MESSAGE, AMOUNT);

    assertThat(offer.getAmount()).isEqualTo(AMOUNT);
  }

  @Test
  void givenValidInputs_whenCreateOffer_thenCreatedAtIsSet() {
    Offer offer = OfferFactory.createOffer(PRODUCT_ID, BUYER, MESSAGE, AMOUNT);

    assertThat(offer.getCreatedAt()).isNotNull();
  }
}
