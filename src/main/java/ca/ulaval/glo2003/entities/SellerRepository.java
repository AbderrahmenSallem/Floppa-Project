package ca.ulaval.glo2003.entities;

public interface SellerRepository {
  void createSeller(Seller seller);

  boolean sellerExists(String sellerId);

  Seller getSellerById(String sellerId);
}
