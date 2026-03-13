package ca.ulaval.glo2003.entities;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;

class OfferTest {

  private static final String MESSAGE =
      "I would like to buy this item today and can pick it up immediately.";
  private static final double AMOUNT = 1500.0;
  private static final String PRODUCT_ID = "product-id-123";
  private static final String BUYER = "buyer-username";

  private Offer offer;

  @BeforeEach
  void setUp() {
    offer = new Offer(PRODUCT_ID, BUYER, MESSAGE, AMOUNT);
  }

  @Test
  void givenOffer_whenGettingMessage_thenReturnsConstructorValue() {
    assertThat(offer.getMessage()).isEqualTo(MESSAGE);
  }

  @Test
  void givenOffer_whenGettingAmount_thenReturnsConstructorValue() {
    assertThat(offer.getAmount()).isEqualTo(AMOUNT);
  }

  @Test
  void givenOffer_whenGettingProductId_thenReturnsConstructorValue() {
    assertThat(offer.getProductId()).isEqualTo(PRODUCT_ID);
  }

  @Test
  void givenOffer_whenGettingBuyer_thenReturnsConstructorValue() {
    assertThat(offer.getBuyer()).isEqualTo(BUYER);
  }

  @Test
  void givenOffer_whenCreated_thenCreatedAtIsAfterStartTime() {
    Instant beforeCreation = Instant.now();

    Offer newOffer = new Offer(PRODUCT_ID, BUYER, MESSAGE, AMOUNT);

    assertThat(newOffer.getCreatedAt()).isAtLeast(beforeCreation);
  }

  @Test
  void givenOffer_whenCreated_thenCreatedAtIsBeforeEndTime() {
    Offer newOffer = new Offer(PRODUCT_ID, BUYER, MESSAGE, AMOUNT);

    Instant afterCreation = Instant.now();

    assertThat(newOffer.getCreatedAt()).isAtMost(afterCreation);
  }

  @Test
  void givenOffer_whenCreated_thenWinnerIsFalseByDefault() {
    assertThat(offer.getWinner()).isFalse();
  }

  @Test
  void givenOffer_whenSettingWinnerToTrue_thenWinnerIsTrue() {
    offer.setWinner(true);

    assertThat(offer.getWinner()).isTrue();
  }
}
