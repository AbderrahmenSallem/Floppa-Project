package ca.ulaval.glo2003.api.responses;

import static com.google.common.truth.Truth.assertThat;

import ca.ulaval.glo2003.entities.Offer;

import org.junit.jupiter.api.Test;

class SelectedOfferResponseTest {

  @Test
  void givenOffer_whenBuildingSelectedOfferResponse_thenUsernameAndAmountAreMapped() {
    Offer offer =
        new Offer(
            "product-1",
            "johnny123",
            "Thank you for your product listing and I can pay and pick up this week for sure.",
            54.24);

    SelectedOfferResponse response = SelectedOfferResponse.from(offer);

    assertThat(response.username).isEqualTo("johnny123");
    assertThat(response.amount).isEqualTo(54.24);
  }
}
