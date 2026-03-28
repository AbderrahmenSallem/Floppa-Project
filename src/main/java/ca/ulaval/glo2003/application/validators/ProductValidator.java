package ca.ulaval.glo2003.application.validators;

import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.InvalidProductPriceException;
import ca.ulaval.glo2003.entities.exceptions.sellerexceptions.SellerNotFoundException;
import ca.ulaval.glo2003.infrastructure.repositories.SellerRepository;

public class ProductValidator {

  private static final double MIN_PRODUCT_PRICE = 1;

  public static void validateCreate(ProductDto dto, String sellerId, SellerRepository sellerRepo) {
    ensureSellerExists(sellerId, sellerRepo);
    ensureValidProductCreationParams(dto);
  }

  private static void ensureValidProductCreationParams(ProductDto dto) {
    if (dto.price < MIN_PRODUCT_PRICE) {
      throw new InvalidProductPriceException("Price must be at least " + MIN_PRODUCT_PRICE);
    }
  }

  private static void ensureSellerExists(String sellerId, SellerRepository sellerRepo) {
    if (!sellerRepo.sellerExists(sellerId)) {
      throw new SellerNotFoundException("Seller not found");
    }
  }
}
