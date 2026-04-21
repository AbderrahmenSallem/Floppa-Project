package ca.ulaval.glo2003.application.assemblers;

import static com.google.common.truth.Truth.assertThat;

import ca.ulaval.glo2003.api.assemblers.OfferAssembler;
import ca.ulaval.glo2003.api.requests.CreateOfferRequest;
import ca.ulaval.glo2003.entities.Offer;

import org.junit.jupiter.api.Test;

class OfferAssemblerTest {

  private static final String PRODUCT_ID = "product-id-123";
  private static final String BUYER = "buyer-username";
  private static final String MESSAGE =
      "I would like to buy this item today and can pick it up immediately.";
  private static final double AMOUNT = 1500.0;

  @Test
  void givenCreateOfferRequest_whenCreatingOffer_thenOfferIsNotNull() {
    // Arrange
    CreateOfferRequest request = new CreateOfferRequest();
    request.message = MESSAGE;
    request.amount = AMOUNT;

    // Act
    Offer offer = OfferAssembler.createOfferFromRequest(request, BUYER, PRODUCT_ID);

    // Assert
    assertThat(offer).isNotNull();
  }

  @Test
  void givenCreateOfferRequest_whenCreatingOffer_thenMessageIsMapped() {
    // Arrange
    CreateOfferRequest request = new CreateOfferRequest();
    request.message = MESSAGE;
    request.amount = AMOUNT;

    // Act
    Offer offer = OfferAssembler.createOfferFromRequest(request, BUYER, PRODUCT_ID);

    // Assert
    assertThat(offer.getMessage()).isEqualTo(MESSAGE);
  }

  @Test
  void givenCreateOfferRequest_whenCreatingOffer_thenAmountIsMapped() {
    // Arrange
    CreateOfferRequest request = new CreateOfferRequest();
    request.message = MESSAGE;
    request.amount = AMOUNT;

    // Act
    Offer offer = OfferAssembler.createOfferFromRequest(request, BUYER, PRODUCT_ID);

    // Assert
    assertThat(offer.getAmount()).isEqualTo(AMOUNT);
  }

  @Test
  void givenCreateOfferRequest_whenCreatingOffer_thenProductIdIsMapped() {
    // Arrange
    CreateOfferRequest request = new CreateOfferRequest();
    request.message = MESSAGE;
    request.amount = AMOUNT;

    // Act
    Offer offer = OfferAssembler.createOfferFromRequest(request, BUYER, PRODUCT_ID);

    // Assert
    assertThat(offer.getProductId()).isEqualTo(PRODUCT_ID);
  }

  @Test
  void givenCreateOfferRequest_whenCreatingOffer_thenBuyerIsMapped() {
    // Arrange
    CreateOfferRequest request = new CreateOfferRequest();
    request.message = MESSAGE;
    request.amount = AMOUNT;

    // Act
    Offer offer = OfferAssembler.createOfferFromRequest(request, BUYER, PRODUCT_ID);

    // Assert
    assertThat(offer.getBuyer()).isEqualTo(BUYER);
  }

  @Test
  void givenCreateOfferRequest_whenCreatingOffer_thenCreatedAtIsSet() {
    // Arrange
    CreateOfferRequest request = new CreateOfferRequest();
    request.message = MESSAGE;
    request.amount = AMOUNT;

    // Act
    Offer offer = OfferAssembler.createOfferFromRequest(request, BUYER, PRODUCT_ID);

    // Assert
    assertThat(offer.getCreatedAt()).isNotNull();
  }
}
