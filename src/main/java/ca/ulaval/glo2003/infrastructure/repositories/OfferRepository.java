package ca.ulaval.glo2003.infrastructure.repositories;

import ca.ulaval.glo2003.entities.Offer;

import java.util.List;

public interface OfferRepository {
  void createOffer(Offer offer);

  boolean offerFromBuyerForPorductIdExists(String buyer, String productId);

  List<Offer> getOffersByProductId(String productId);

  void acceptOfferForProduct(String buyer, String productId);
}
