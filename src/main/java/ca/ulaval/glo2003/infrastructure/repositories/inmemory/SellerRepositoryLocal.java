package ca.ulaval.glo2003.infrastructure.repositories.inmemory;

import ca.ulaval.glo2003.entities.Seller;
import ca.ulaval.glo2003.infrastructure.repositories.SellerRepository;

import java.util.HashMap;

public class SellerRepositoryLocal implements SellerRepository {

  private HashMap<String, Seller> sellers;

  public SellerRepositoryLocal() {
    sellers = new HashMap<>();
  }

  @Override
  public void createSeller(Seller seller) {
    sellers.put(seller.getId(), seller);
  }

  public boolean sellerExists(String sellerId) {
    return sellers.containsKey(sellerId);
  }

  @Override
  public Seller getSellerById(String sellerId) {
    return sellers.get(sellerId);
  }
}
