package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.application.dtos.SellerDto;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.Seller;
import ca.ulaval.glo2003.entities.exceptions.sellerexceptions.InvalidSellerAgeException;
import ca.ulaval.glo2003.entities.exceptions.sellerexceptions.SellerNotFoundException;
import ca.ulaval.glo2003.entities.factories.SellerFactory;
import ca.ulaval.glo2003.infrastructure.repositories.OfferRepository;
import ca.ulaval.glo2003.infrastructure.repositories.ProductRepository;
import ca.ulaval.glo2003.infrastructure.repositories.SellerRepository;

import jakarta.inject.Inject;

import java.time.LocalDate;
import java.util.List;

public class SellerServiceImpl {

  private static final int MIN_SELLER_AGE = 18;

  @Inject private SellerRepository repository;
  @Inject private ProductRepository productRepository;
  @Inject private OfferRepository offerRepository;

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

  public Seller getSeller(String sellerId) {
    if (!repository.sellerExists(sellerId)) {
      throw new SellerNotFoundException("Seller with id " + sellerId + " not found");
    }
    return repository.getSellerById(sellerId);
  }

  public List<Product> getProducts(String sellerId) {
    return productRepository.getProducts(sellerId);
  }

  public List<Offer> getOffersByProductId(String productId) {
    return offerRepository.getOffersByProductId(productId);
  }
}
