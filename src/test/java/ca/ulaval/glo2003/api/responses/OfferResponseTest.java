package ca.ulaval.glo2003.api.responses;

import static com.google.common.truth.Truth.assertThat;

import ca.ulaval.glo2003.entities.Offer;

import org.junit.jupiter.api.Test;

import java.util.List;

class OfferResponseTest {

  @Test
  void givenNoOffer_whenBuildingOfferResponse_thenCountIsZeroAndAmountsAreNullAndItemsIsEmpty() {
    OfferResponse response = OfferResponse.from(List.of());

    assertThat(response.count).isEqualTo(0);
    assertThat(response.avgAmount).isNull();
    assertThat(response.minAmount).isNull();
    assertThat(response.maxAmount).isNull();
    assertThat(response.items).isEmpty();
  }

  @Test
  void givenOffers_whenBuildingOfferResponse_thenStatsAndItemsAreMapped() {
    Offer offer1 =
        new Offer(
            "product-1",
            "johnny123",
            "Thank you for your product listing and I can pay and pick up this week for sure.",
            34.22);
    Offer offer2 =
        new Offer(
            "product-1",
            "sammy456",
            "I like your product and I can transfer the money today and pick up immediately.",
            34.24);

    OfferResponse response = OfferResponse.from(List.of(offer1, offer2));

    assertThat(response.count).isEqualTo(2);
    assertThat(response.avgAmount).isWithin(0.000001).of(34.23);
    assertThat(response.minAmount).isEqualTo(34.22);
    assertThat(response.maxAmount).isEqualTo(34.24);
    assertThat(response.items).hasSize(2);
    assertThat(response.items.get(0).username).isEqualTo("johnny123");
    assertThat(response.items.get(0).amount).isEqualTo(34.22);
    assertThat(response.items.get(0).message)
        .isEqualTo(
            "Thank you for your product listing and I can pay and pick up this week for sure.");
    assertThat(response.items.get(1).username).isEqualTo("sammy456");
    assertThat(response.items.get(1).amount).isEqualTo(34.24);
    assertThat(response.items.get(1).message)
        .isEqualTo(
            "I like your product and I can transfer the money today and pick up immediately.");
  }
}
