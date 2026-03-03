package ca.ulaval.glo2003.infrastructure.repositories;

import ca.ulaval.glo2003.entities.Offer;

public interface IOfferRepository {
  public void createOffer(Offer offer);

  public boolean offerFromBuyerForPorductIdExists(String buyer, String productId);
}
