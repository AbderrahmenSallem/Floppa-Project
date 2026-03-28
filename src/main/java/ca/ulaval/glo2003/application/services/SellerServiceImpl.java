package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.application.dtos.SellerDto;
import ca.ulaval.glo2003.application.validators.SellerValidator;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.Seller;
import ca.ulaval.glo2003.entities.exceptions.sellerExceptions.SellerNotFoundException;
import ca.ulaval.glo2003.entities.factories.SellerFactory;
import ca.ulaval.glo2003.infrastructure.repositories.OfferRepository;
import ca.ulaval.glo2003.infrastructure.repositories.ProductRepository;
import ca.ulaval.glo2003.infrastructure.repositories.SellerRepository;

import jakarta.inject.Inject;

import java.util.List;

public class SellerServiceImpl {

  @Inject private SellerRepository repository;
  @Inject private ProductRepository productRepository;
  @Inject private OfferRepository offerRepository;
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

  public List<Product> getProducts(String sellerId) {
    return productRepository.getProducts(sellerId);
  }

  public List<Offer> getOffersByProductId(String productId) {
    return offerRepository.getOffersByProductId(productId);
  }
}
