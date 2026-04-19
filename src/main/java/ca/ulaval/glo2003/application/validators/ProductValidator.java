package ca.ulaval.glo2003.application.validators;

import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductRepository;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.InvalidProductPriceException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductAlreadySoldException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductNotFoundException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductNotOwnedBySellerException;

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

  public void ensureSellerOwnsProduct(String sellerId, String productId) {
    Product product = productRepository.getProduct(productId);
    if (!product.getSellerId().equals(sellerId)) {
      throw new ProductNotOwnedBySellerException(
          "Seller with id " + sellerId + " does not own product with id " + productId);
    }
  }
}
