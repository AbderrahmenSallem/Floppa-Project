package ca.ulaval.glo2003.api.responses;

import ca.ulaval.glo2003.entities.Offer;

import jakarta.json.bind.annotation.JsonbPropertyOrder;

@JsonbPropertyOrder({"username", "amount"})
public class SelectedOfferResponse {

  public String username;
  public Double amount;

  public static SelectedOfferResponse from(Offer offer) {
    SelectedOfferResponse response = new SelectedOfferResponse();
    response.username = offer.getBuyer();
    response.amount = offer.getAmount();
    return response;
  }
}
