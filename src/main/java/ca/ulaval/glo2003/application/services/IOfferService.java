package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.application.dtos.OfferDto;
import ca.ulaval.glo2003.entities.Offer;

public interface IOfferService {
  public Offer createOffer(OfferDto dto);
}
