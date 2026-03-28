package ca.ulaval.glo2003.application.validators;

import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.InvalidProductPriceException;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.ProductAlreadySoldException;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.ProductNotFoundException;
import ca.ulaval.glo2003.infrastructure.repositories.ProductRepository;

import jakarta.inject.Inject;

public class ProductValidator {

  private static final double MIN_PRODUCT_PRICE = 1;

  @Inject private ProductRepository productRepository;

  public void ensureValidPrice(ProductDto dto) {
    if (dto.price < MIN_PRODUCT_PRICE) {
      throw new InvalidProductPriceException("Price must be at least " + MIN_PRODUCT_PRICE);
    }
  }

  public void ensureProductExists(String productId) {
    if (!productRepository.productExists(productId)) {
      throw new ProductNotFoundException("Product with id " + productId + " does not exist");
    }
  }

  public void ensureProductNotSold(String productId) {
    if (!productRepository.productAvailableForSale(productId)) {
      throw new ProductAlreadySoldException(
          "Product with id " + productId + " has already been sold");
    }
  }
}
