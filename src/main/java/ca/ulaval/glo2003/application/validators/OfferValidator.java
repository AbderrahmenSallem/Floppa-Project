package ca.ulaval.glo2003.application.validators;

import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.OfferRepository;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductRepository;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.BuyerOfferOnProductAlreadyExistsException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.InvalidMessageLengthException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.InvalidOfferAmountException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.NoOfferOnProductByBuyerException;

import jakarta.inject.Inject;

public class OfferValidator {

  private static final int MIN_MESSAGE_LENGTH = 50;

  @Inject private OfferRepository offerRepository;
  @Inject private ProductRepository productRepository;

  public void ensureValidOfferParams(Offer offer) {
    Product product = productRepository.getProduct(offer.getProductId());
    if (offer.getAmount() <= product.getPrice()) {
      throw new InvalidOfferAmountException("Offer amount must be greater than the product price");
    }
    if (offer.getMessage().length() < MIN_MESSAGE_LENGTH) {
      throw new InvalidMessageLengthException(
          "Offer message must be at least " + MIN_MESSAGE_LENGTH + " characters long");
    }
  }

  public void ensureBuyerHasNoOfferOnProduct(Offer offer) {
    if (offerRepository.offerFromBuyerForProductIdExists(offer.getBuyer(), offer.getProductId())) {
      throw new BuyerOfferOnProductAlreadyExistsException(
          "Buyer " + offer.getBuyer() + " already has an offer on product " + offer.getProductId());
    }
  }

  public void ensureBuyerHasOfferOnProduct(String buyer, String productId) {
    if (!offerRepository.offerFromBuyerForProductIdExists(buyer, productId)) {
      throw new NoOfferOnProductByBuyerException(
          "Buyer " + buyer + " does not have an offer on product " + productId);
    }
  }
}
