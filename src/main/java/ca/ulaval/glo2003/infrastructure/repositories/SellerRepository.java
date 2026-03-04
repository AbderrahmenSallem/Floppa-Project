package ca.ulaval.glo2003.infrastructure.repositories;

import ca.ulaval.glo2003.entities.Seller;

public interface SellerRepository {
  void createSeller(Seller seller);

  boolean sellerExists(String sellerId);

  Seller getSellerById(String sellerId);
}
