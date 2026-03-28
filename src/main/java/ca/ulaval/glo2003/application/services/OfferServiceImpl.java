package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.api.assemblers.OfferAssembler;
import ca.ulaval.glo2003.application.dtos.OfferDto;
import ca.ulaval.glo2003.application.validators.OfferValidator;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.infrastructure.repositories.OfferRepository;
import ca.ulaval.glo2003.infrastructure.repositories.ProductRepository;
import ca.ulaval.glo2003.infrastructure.repositories.SellerRepository;

import jakarta.inject.Inject;

public class OfferServiceImpl {

  @Inject private OfferRepository repository;
  @Inject private ProductRepository productRepository;
  @Inject private SellerRepository sellerRepository;

  public Offer createOffer(OfferDto dto) {
    OfferValidator.validateCreate(dto, productRepository, repository);
    Offer offer = OfferAssembler.createOfferFromOfferDto(dto);
    repository.createOffer(offer);
    return offer;
  }

  public void acceptOffer(String sellerId, String productId, String buyer) {
    OfferValidator.validateAccept(
        sellerId, productId, buyer, productRepository, sellerRepository, repository);
    repository.acceptOfferForProduct(buyer, productId);
    productRepository.sellProduct(productId);
  }
}
