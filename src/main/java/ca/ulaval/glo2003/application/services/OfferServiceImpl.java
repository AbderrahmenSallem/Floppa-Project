package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.application.validators.OfferValidator;
import ca.ulaval.glo2003.application.validators.ProductValidator;
import ca.ulaval.glo2003.application.validators.SellerValidator;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.OfferRepository;
import ca.ulaval.glo2003.entities.ProductRepository;

import jakarta.inject.Inject;

public class OfferServiceImpl {

  @Inject private OfferRepository repository;
  @Inject private ProductRepository productRepository;
  @Inject private ProductValidator productValidator;
  @Inject private OfferValidator offerValidator;
  @Inject private SellerValidator sellerValidator;

  public Offer createOffer(Offer offer) {
    productValidator.ensureProductExists(offer.getProductId());
    productValidator.ensureProductNotSold(offer.getProductId());
    offerValidator.ensureValidOfferParams(offer);
    offerValidator.ensureBuyerHasNoOfferOnProduct(offer);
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
