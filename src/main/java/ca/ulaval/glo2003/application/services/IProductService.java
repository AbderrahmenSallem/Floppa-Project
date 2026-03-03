package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.application.dtos.ProductFilterDto;
import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;
import ca.ulaval.glo2003.entities.Product;

import java.util.List;

public interface IProductService {
  public Product createProduct(ProductDto dto, String sellerId);

  public List<ProductSummaryDto> getProducts(ProductFilterDto filter);

  public ProductSummaryDto getProduct(String productId);
}
