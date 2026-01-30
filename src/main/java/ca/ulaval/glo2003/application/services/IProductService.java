package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.entities.Product;

public interface IProductService {
  public Product createProduct(ProductDto dto, String sellerId);
}
