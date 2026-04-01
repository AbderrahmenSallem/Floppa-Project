package ca.ulaval.glo2003.application.assemblers;

import static com.google.common.truth.Truth.assertThat;

import ca.ulaval.glo2003.api.assemblers.OfferAssembler;
import ca.ulaval.glo2003.api.requests.CreateOfferRequest;
import ca.ulaval.glo2003.application.dtos.OfferDto;
import ca.ulaval.glo2003.entities.Offer;

import org.junit.jupiter.api.Test;

class OfferAssemblerTest {

  private static final String PRODUCT_ID = "product-id-123";
  private static final String BUYER = "buyer-username";
  private static final String MESSAGE =
      "I would like to buy this item today and can pick it up immediately.";
  private static final double AMOUNT = 1500.0;

  @Test
  void givenCreateOfferRequest_whenCreatingOfferDto_thenDtoIsNotNull() {
    CreateOfferRequest request = new CreateOfferRequest();
    request.message = MESSAGE;
    request.amount = AMOUNT;

    OfferDto dto = OfferAssembler.createOfferDtoFromCreateOfferRequest(request, BUYER, PRODUCT_ID);

    assertThat(dto).isNotNull();
  }

  @Test
  void givenCreateOfferRequest_whenCreatingOfferDto_thenMessageIsMapped() {
    CreateOfferRequest request = new CreateOfferRequest();
    request.message = MESSAGE;
    request.amount = AMOUNT;

    OfferDto dto = OfferAssembler.createOfferDtoFromCreateOfferRequest(request, BUYER, PRODUCT_ID);

    assertThat(dto.message).isEqualTo(MESSAGE);
  }

  @Test
  void givenCreateOfferRequest_whenCreatingOfferDto_thenAmountIsMapped() {
    CreateOfferRequest request = new CreateOfferRequest();
    request.message = MESSAGE;
    request.amount = AMOUNT;

    OfferDto dto = OfferAssembler.createOfferDtoFromCreateOfferRequest(request, BUYER, PRODUCT_ID);

    assertThat(dto.amount).isEqualTo(AMOUNT);
  }

  @Test
  void givenCreateOfferRequest_whenCreatingOfferDto_thenProductIdIsMapped() {
    CreateOfferRequest request = new CreateOfferRequest();
    request.message = MESSAGE;
    request.amount = AMOUNT;

    OfferDto dto = OfferAssembler.createOfferDtoFromCreateOfferRequest(request, BUYER, PRODUCT_ID);

    assertThat(dto.productId).isEqualTo(PRODUCT_ID);
  }

  @Test
  void givenCreateOfferRequest_whenCreatingOfferDto_thenBuyerIsMapped() {
    CreateOfferRequest request = new CreateOfferRequest();
    request.message = MESSAGE;
    request.amount = AMOUNT;

    OfferDto dto = OfferAssembler.createOfferDtoFromCreateOfferRequest(request, BUYER, PRODUCT_ID);

    assertThat(dto.buyer).isEqualTo(BUYER);
  }

  @Test
  void givenOfferDto_whenCreatingOffer_thenOfferIsNotNull() {
    OfferDto dto = new OfferDto();
    dto.productId = PRODUCT_ID;
    dto.buyer = BUYER;
    dto.message = MESSAGE;
    dto.amount = AMOUNT;

    Offer offer = OfferAssembler.createOfferFromOfferDto(dto);

    assertThat(offer).isNotNull();
  }

  @Test
  void givenOfferDto_whenCreatingOffer_thenProductIdIsMapped() {
    OfferDto dto = new OfferDto();
    dto.productId = PRODUCT_ID;
    dto.buyer = BUYER;
    dto.message = MESSAGE;
    dto.amount = AMOUNT;

    Offer offer = OfferAssembler.createOfferFromOfferDto(dto);

    assertThat(offer.getProductId()).isEqualTo(PRODUCT_ID);
  }

  @Test
  void givenOfferDto_whenCreatingOffer_thenBuyerIsMapped() {
    OfferDto dto = new OfferDto();
    dto.productId = PRODUCT_ID;
    dto.buyer = BUYER;
    dto.message = MESSAGE;
    dto.amount = AMOUNT;

    Offer offer = OfferAssembler.createOfferFromOfferDto(dto);

    assertThat(offer.getBuyer()).isEqualTo(BUYER);
  }

  @Test
  void givenOfferDto_whenCreatingOffer_thenMessageIsMapped() {
    OfferDto dto = new OfferDto();
    dto.productId = PRODUCT_ID;
    dto.buyer = BUYER;
    dto.message = MESSAGE;
    dto.amount = AMOUNT;

    Offer offer = OfferAssembler.createOfferFromOfferDto(dto);

    assertThat(offer.getMessage()).isEqualTo(MESSAGE);
  }

  @Test
  void givenOfferDto_whenCreatingOffer_thenAmountIsMapped() {
    OfferDto dto = new OfferDto();
    dto.productId = PRODUCT_ID;
    dto.buyer = BUYER;
    dto.message = MESSAGE;
    dto.amount = AMOUNT;

    Offer offer = OfferAssembler.createOfferFromOfferDto(dto);

    assertThat(offer.getAmount()).isEqualTo(AMOUNT);
  }

  @Test
  void givenOfferDto_whenCreatingOffer_thenCreatedAtIsSet() {
    OfferDto dto = new OfferDto();
    dto.productId = PRODUCT_ID;
    dto.buyer = BUYER;
    dto.message = MESSAGE;
    dto.amount = AMOUNT;

    Offer offer = OfferAssembler.createOfferFromOfferDto(dto);

    assertThat(offer.getCreatedAt()).isNotNull();
  }
}
