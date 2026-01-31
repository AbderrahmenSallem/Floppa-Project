package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.application.assemblers.ProductAssembler;
import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.InvalidProductPriceException;
import ca.ulaval.glo2003.entities.exceptions.sellerExceptions.SellerNotFoundException;
import ca.ulaval.glo2003.infrastructure.repositories.IProductRepository;
import ca.ulaval.glo2003.infrastructure.repositories.ISellerRepository;

import jakarta.inject.Inject;

public class ProductService implements IProductService {

  private static final double MIN_PRODUCT_PRICE = 1;

  @Inject private IProductRepository repository;
  @Inject private ISellerRepository sellerRepository;

  @Override
  public Product createProduct(ProductDto dto, String sellerId) {
    ensureSellerExists(sellerId);
    ensureValidProductCreationParams(dto);
    Product product = ProductAssembler.createProductFromProductDto(dto);
    repository.createProduct(product);
    return product;
  }

  private void ensureValidProductCreationParams(ProductDto dto) {
    if (dto.price < MIN_PRODUCT_PRICE) {
      throw new InvalidProductPriceException("Price must be at least 1");
    }
  }

  private void ensureSellerExists(String sellerId) {
    if (!sellerRepository.sellerExists(sellerId)) {
      throw new SellerNotFoundException("Seller with id " + sellerId + " not found");
    }
  }
}
