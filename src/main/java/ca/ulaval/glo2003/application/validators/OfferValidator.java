package ca.ulaval.glo2003.application.validators;

import ca.ulaval.glo2003.application.dtos.OfferDto;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.BuyerOfferOnProductAlreadyExistsException;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.InvalidMessageLengthException;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.InvalidOfferAmountException;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.NoOfferOnProductByBuyerException;
import ca.ulaval.glo2003.infrastructure.repositories.OfferRepository;
import ca.ulaval.glo2003.infrastructure.repositories.ProductRepository;

import jakarta.inject.Inject;

public class OfferValidator {

  private static final int MIN_MESSAGE_LENGTH = 50;

  @Inject private OfferRepository offerRepository;
  @Inject private ProductRepository productRepository;

  public void ensureValidOfferParams(OfferDto dto) {
    Product product = productRepository.getProduct(dto.productId);
    if (dto.amount <= product.getPrice()) {
      throw new InvalidOfferAmountException("Offer amount must be greater than the product price");
    }
    if (dto.message.length() < MIN_MESSAGE_LENGTH) {
      throw new InvalidMessageLengthException(
          "Offer message must be at least " + MIN_MESSAGE_LENGTH + " characters long");
    }
  }

  public void ensureBuyerHasNoOfferOnProduct(OfferDto dto) {
    if (offerRepository.offerFromBuyerForPorductIdExists(dto.buyer, dto.productId)) {
      throw new BuyerOfferOnProductAlreadyExistsException(
          "Buyer " + dto.buyer + " already has an offer on product " + dto.productId);
    }
  }

  public void ensureBuyerHasOfferOnProduct(String buyer, String productId) {
    if (!offerRepository.offerFromBuyerForPorductIdExists(buyer, productId)) {
      throw new NoOfferOnProductByBuyerException(
          "Buyer " + buyer + " does not have an offer on product " + productId);
    }
  }
}
