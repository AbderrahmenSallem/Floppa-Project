package ca.ulaval.glo2003.entities;

import java.util.List;

public interface OfferRepository {
  void createOffer(Offer offer);

  boolean offerFromBuyerForProductIdExists(String buyer, String productId);

  List<Offer> getOffersByProductId(String productId);

  void acceptOfferForProduct(String buyer, String productId);
}
