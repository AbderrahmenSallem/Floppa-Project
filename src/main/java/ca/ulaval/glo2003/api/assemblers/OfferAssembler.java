package ca.ulaval.glo2003.api.assemblers;

import ca.ulaval.glo2003.api.requests.CreateOfferRequest;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.factories.OfferFactory;

public class OfferAssembler {

  public static Offer createOfferFromRequest(
      CreateOfferRequest request, String buyer, String productId) {
    return OfferFactory.createOffer(productId, buyer, request.message, request.amount);
  }
}
