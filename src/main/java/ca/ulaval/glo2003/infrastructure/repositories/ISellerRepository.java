package ca.ulaval.glo2003.infrastructure.repositories;

import ca.ulaval.glo2003.entities.Seller;

public interface ISellerRepository {
  public void createSeller(Seller seller);

  public boolean sellerExists(String sellerId);

  public Seller getSellerById(String sellerId);
}
