package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.application.dtos.SellerDto;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.Seller;
import ca.ulaval.glo2003.entities.exceptions.sellerExceptions.InvalidSellerAgeException;
import ca.ulaval.glo2003.entities.exceptions.sellerExceptions.SellerNotFoundException;
import ca.ulaval.glo2003.entities.factories.SellerFactory;
import ca.ulaval.glo2003.infrastructure.repositories.IOfferRepository;
import ca.ulaval.glo2003.infrastructure.repositories.IProductRepository;
import ca.ulaval.glo2003.infrastructure.repositories.ISellerRepository;

import jakarta.inject.Inject;

import java.time.LocalDate;
import java.util.List;

public class SellerService implements ISellerService {

  private static final int MIN_SELLER_AGE = 18;

  @Inject private ISellerRepository repository;
  @Inject private IProductRepository productRepository;
  @Inject private IOfferRepository offerRepository;

  @Override
  public Seller createSeller(SellerDto dto) {
    ensureValidSeller(dto);

    Seller seller =
        new SellerFactory().create(dto.name, dto.birthdate, dto.email, dto.phoneNumber, dto.bio);
    repository.createSeller(seller);
    return seller;
  }

  private void ensureValidSeller(SellerDto dto) {
    if (dto.birthdate != null
        && !dto.birthdate.isEmpty()
        && LocalDate.now().getYear() - LocalDate.parse(dto.birthdate).getYear() < MIN_SELLER_AGE) {
      throw new InvalidSellerAgeException(
          String.format("Seller must be %s or older", MIN_SELLER_AGE));
    }
  }

  public boolean sellerExists(String sellerId) {
    return repository.sellerExists(sellerId);
  }

  @Override
  public Seller getSeller(String sellerId) {
    if (!repository.sellerExists(sellerId)) {
      throw new SellerNotFoundException("Seller with id " + sellerId + " not found");
    }
    return repository.getSellerById(sellerId);
  }

  @Override
  public List<Product> getProducts(String sellerId) {
    return productRepository.getProducts(sellerId);
  }

  @Override
  public List<Offer> getOffersByProductId(String productId) {
    return offerRepository.getOffersByProductId(productId);
  }
}
