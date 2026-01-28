package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.application.dtos.SellerDto;
import ca.ulaval.glo2003.entities.Seller;

public interface ISellerService {
  public Seller createSeller(SellerDto dto);
}
