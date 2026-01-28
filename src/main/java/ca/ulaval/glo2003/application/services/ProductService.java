package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.application.assemblers.ProductAssembler;
import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.application.repositories.IProductRepository;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.exceptions.InvalidProductPriceException;

import jakarta.inject.Inject;

public class ProductService implements IProductService {

  private static final double MIN_PRODUCT_PRICE = 1;

  @Inject private IProductRepository repository;

  @Override
  public Product createProduct(ProductDto dto) {
    validateProductCreationParams(dto);
    Product product = ProductAssembler.createProductFromProductDto(dto);
    repository.saveProduct(product);
    return product;
  }

  public void validateProductCreationParams(ProductDto dto) {
    if (dto.price < MIN_PRODUCT_PRICE) {
      throw new InvalidProductPriceException("Price must be at least 1");
    }
  }
}