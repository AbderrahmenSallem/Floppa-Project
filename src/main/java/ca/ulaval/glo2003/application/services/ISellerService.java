package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.application.dtos.SellerDto;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.Seller;

import java.util.List;

public interface ISellerService {
  public Seller createSeller(SellerDto dto);

  public Seller getSeller(String sellerId);

  public List<Product> getProducts(String sellerId);

  public List<Offer> getOffersByProductId(String username);
}
