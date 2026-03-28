package ca.ulaval.glo2003.api.assemblers;

import ca.ulaval.glo2003.api.requests.CreateOfferRequest;
import ca.ulaval.glo2003.application.dtos.OfferDto;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.factories.OfferFactory;

public class OfferAssembler {
  public static OfferDto createOfferDtoFromOfferRequest(
      CreateOfferRequest offerRequest, String buyer, String productId) {
    OfferDto offerDtoFromRequest = new OfferDto();
    offerDtoFromRequest.message = offerRequest.message;
    offerDtoFromRequest.amount = offerRequest.amount;
    offerDtoFromRequest.productId = productId;
    offerDtoFromRequest.buyer = buyer;
    return offerDtoFromRequest;
  }

  public static OfferDto createProductDtoFromProductRequest(
      CreateOfferRequest offerRequest, String buyer, String productId) {
    return createOfferDtoFromOfferRequest(offerRequest, buyer, productId);
  }

  public static Offer createOfferFromOfferDto(OfferDto offerDto) {
    return OfferFactory.createOffer(
        offerDto.productId, offerDto.buyer, offerDto.message, offerDto.amount);
  }
}
