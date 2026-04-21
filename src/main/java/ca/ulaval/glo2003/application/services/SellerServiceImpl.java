package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.application.dtos.SellerDto;
import ca.ulaval.glo2003.application.validators.SellerValidator;
import ca.ulaval.glo2003.entities.Seller;
import ca.ulaval.glo2003.entities.SellerRepository;
import ca.ulaval.glo2003.entities.exceptions.sellerexceptions.SellerNotFoundException;
import ca.ulaval.glo2003.entities.factories.SellerFactory;

import jakarta.inject.Inject;

public class SellerServiceImpl {

  @Inject private SellerRepository repository;
  @Inject private SellerValidator sellerValidator;

  public Seller createSeller(SellerDto dto) {
    sellerValidator.ensureValidAge(dto);
    Seller seller =
        new SellerFactory().create(dto.name, dto.birthdate, dto.email, dto.phoneNumber, dto.bio);
    repository.createSeller(seller);
    return seller;
  }

  public boolean sellerExists(String sellerId) {
    return repository.sellerExists(sellerId);
  }

  public Seller getSeller(String sellerId) {
    if (!repository.sellerExists(sellerId)) {
      throw new SellerNotFoundException("Seller with id " + sellerId + " not found");
    }
    return repository.getSellerById(sellerId);
  }
}
