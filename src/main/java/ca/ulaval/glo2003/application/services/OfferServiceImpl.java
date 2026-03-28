package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.application.assemblers.OfferAssembler;
import ca.ulaval.glo2003.application.dtos.OfferDto;
import ca.ulaval.glo2003.application.validators.OfferValidator;
import ca.ulaval.glo2003.application.validators.ProductValidator;
import ca.ulaval.glo2003.application.validators.SellerValidator;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.infrastructure.repositories.OfferRepository;
import ca.ulaval.glo2003.infrastructure.repositories.ProductRepository;

import jakarta.inject.Inject;

public class OfferServiceImpl {
  private static final double MIN_MESSAGE_LENGTH = 50;

  @Inject private OfferRepository repository;
  @Inject private ProductRepository productRepository;
  @Inject private ProductValidator productValidator;
  @Inject private OfferValidator offerValidator;
  @Inject private SellerValidator sellerValidator;

  public Offer createOffer(OfferDto dto) {
    productValidator.ensureProductExists(dto.productId);
    productValidator.ensureProductNotSold(dto.productId);
    offerValidator.ensureValidOfferParams(dto);
    offerValidator.ensureBuyerHasNoOfferOnProduct(dto);
    Offer offer = OfferAssembler.createOfferFromOfferDto(dto);
    repository.createOffer(offer);
    return offer;
  }

  public void acceptOffer(String sellerId, String productId, String buyer) {
    productValidator.ensureProductExists(productId);
    sellerValidator.ensureSellerExists(sellerId);
    productValidator.ensureProductNotSold(productId);
    offerValidator.ensureBuyerHasOfferOnProduct(buyer, productId);
    repository.acceptOfferForProduct(buyer, productId);
    productRepository.sellProduct(productId);
  }
}
