package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.application.assemblers.OfferAssembler;
import ca.ulaval.glo2003.application.dtos.OfferDto;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.BuyerOfferOnProductAlreadyExistsException;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.InvalidMessageLengthException;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.InvalidOfferAmountException;
import ca.ulaval.glo2003.entities.exceptions.offerExceptions.NoOfferOnProductByBuyerException;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.ProductAlreadySoldException;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.ProductNotFoundException;
import ca.ulaval.glo2003.entities.exceptions.sellerExceptions.SellerNotFoundException;
import ca.ulaval.glo2003.infrastructure.repositories.OfferRepository;
import ca.ulaval.glo2003.infrastructure.repositories.ProductRepository;
import ca.ulaval.glo2003.infrastructure.repositories.SellerRepository;

import jakarta.inject.Inject;

public class OfferServiceImpl {
  private static final double MIN_MESSAGE_LENGTH = 50;

  @Inject private OfferRepository repository;
  @Inject private ProductRepository productRepository;
  @Inject private SellerRepository sellerRepository;

  public Offer createOffer(OfferDto dto) {
    ensureProductExists(dto.productId);
    ensureProductNotSold(dto.productId);
    ensureValidOfferCreationParams(dto);
    ensureBuyerDoesntHaveOfferOnProduct(dto);
    Offer offer = OfferAssembler.createOfferFromOfferDto(dto);
    repository.createOffer(offer);
    return offer;
  }

  private void ensureValidOfferCreationParams(OfferDto dto) {
    Product product = productRepository.getProduct(dto.productId);
    if (dto.amount <= product.getPrice()) {
      throw new InvalidOfferAmountException("Offer amount must be greater than the product price");
    }
    if (dto.message.length() < MIN_MESSAGE_LENGTH) {
      throw new InvalidMessageLengthException("Offer message must be at least 50 characters long");
    }
  }

  private void ensureBuyerDoesntHaveOfferOnProduct(OfferDto dto) {
    if (repository.offerFromBuyerForPorductIdExists(dto.buyer, dto.productId)) {
      throw new BuyerOfferOnProductAlreadyExistsException(
          "Buyer " + dto.buyer + " already has an offer on product " + dto.productId);
    }
  }

  private void ensureBuyerHaeOfferOnProduct(String buyer, String productId) {
    if (!repository.offerFromBuyerForPorductIdExists(buyer, productId)) {
      throw new NoOfferOnProductByBuyerException(
          "Buyer " + buyer + " does not have an offer on product " + productId);
    }
  }

  private void ensureProductExists(String productId) {
    if (!productRepository.productExists(productId)) {
      throw new ProductNotFoundException("Product with id " + productId + " does not exist");
    }
  }

  private void ensureProductNotSold(String productId) {
    if (!productRepository.productAvailableForSale(productId)) {
      throw new ProductAlreadySoldException(
          "Product with id " + productId + " has already been sold");
    }
  }

  private void ensureSellerExists(String sellerId) {
    if (!sellerRepository.sellerExists(sellerId)) {
      throw new SellerNotFoundException("Seller with id " + sellerId + " does not exist");
    }
  }

  public void acceptOffer(String sellerId, String productId, String buyer) {
    ensureProductExists(productId);
    ensureSellerExists(sellerId);
    ensureProductNotSold(productId);
    ensureBuyerHaeOfferOnProduct(buyer, productId);
    repository.acceptOfferForProduct(buyer, productId);
    productRepository.sellProduct(productId);
  }
}
