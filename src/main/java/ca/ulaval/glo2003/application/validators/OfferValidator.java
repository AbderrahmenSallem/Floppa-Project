package ca.ulaval.glo2003.application.validators;

import ca.ulaval.glo2003.application.dtos.OfferDto;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.BuyerOfferOnProductAlreadyExistsException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.InvalidMessageLengthException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.InvalidOfferAmountException;
import ca.ulaval.glo2003.entities.exceptions.offerexceptions.NoOfferOnProductByBuyerException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductAlreadySoldException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductNotFoundException;
import ca.ulaval.glo2003.entities.exceptions.sellerexceptions.SellerNotFoundException;
import ca.ulaval.glo2003.infrastructure.repositories.OfferRepository;
import ca.ulaval.glo2003.infrastructure.repositories.ProductRepository;
import ca.ulaval.glo2003.infrastructure.repositories.SellerRepository;

public class OfferValidator {

  private static final double MIN_MESSAGE_LENGTH = 50;

  public static void validateCreate(
      OfferDto dto, ProductRepository productRepo, OfferRepository offerRepo) {
    ensureProductExists(dto.productId, productRepo);
    ensureProductNotSold(dto.productId, productRepo);
    ensureValidOfferCreationParams(dto, productRepo);
    ensureBuyerDoesntHaveOfferOnProduct(dto, offerRepo);
  }

  public static void validateAccept(
      String sellerId,
      String productId,
      String buyer,
      ProductRepository productRepo,
      SellerRepository sellerRepo,
      OfferRepository offerRepo) {
    ensureProductExists(productId, productRepo);
    ensureSellerExists(sellerId, sellerRepo);
    ensureProductNotSold(productId, productRepo);
    ensureBuyerHasOfferOnProduct(buyer, productId, offerRepo);
  }

  private static void ensureValidOfferCreationParams(
      OfferDto dto, ProductRepository productRepo) {
    Product product = productRepo.getProduct(dto.productId);
    if (dto.amount <= product.getPrice()) {
      throw new InvalidOfferAmountException("Offer amount must be greater than the product price");
    }
    if (dto.message.length() < MIN_MESSAGE_LENGTH) {
      throw new InvalidMessageLengthException("Offer message must be at least 50 characters long");
    }
  }

  private static void ensureBuyerDoesntHaveOfferOnProduct(OfferDto dto, OfferRepository offerRepo) {
    if (offerRepo.offerFromBuyerForPorductIdExists(dto.buyer, dto.productId)) {
      throw new BuyerOfferOnProductAlreadyExistsException(
          "Buyer " + dto.buyer + " already has an offer on product " + dto.productId);
    }
  }

  private static void ensureBuyerHasOfferOnProduct(
      String buyer, String productId, OfferRepository offerRepo) {
    if (!offerRepo.offerFromBuyerForPorductIdExists(buyer, productId)) {
      throw new NoOfferOnProductByBuyerException(
          "Buyer " + buyer + " does not have an offer on product " + productId);
    }
  }

  private static void ensureProductExists(String productId, ProductRepository productRepo) {
    if (!productRepo.productExists(productId)) {
      throw new ProductNotFoundException("Product with id " + productId + " does not exist");
    }
  }

  private static void ensureProductNotSold(String productId, ProductRepository productRepo) {
    if (!productRepo.productAvailableForSale(productId)) {
      throw new ProductAlreadySoldException(
          "Product with id " + productId + " has already been sold");
    }
  }

  private static void ensureSellerExists(String sellerId, SellerRepository sellerRepo) {
    if (!sellerRepo.sellerExists(sellerId)) {
      throw new SellerNotFoundException("Seller with id " + sellerId + " does not exist");
    }
  }
}
