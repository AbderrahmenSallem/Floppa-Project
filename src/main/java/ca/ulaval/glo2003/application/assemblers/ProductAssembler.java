package ca.ulaval.glo2003.application.assemblers;

import ca.ulaval.glo2003.api.requests.CreateProductRequest;
import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.factories.ProductFactory;

public class ProductAssembler {

  public static ProductDto createProductDtoFromProductRequest(
      CreateProductRequest productRequest, String sellerId) {
    ProductDto productDtoFromRequest = new ProductDto();
    productDtoFromRequest.title = productRequest.title;
    productDtoFromRequest.description = productRequest.description;
    productDtoFromRequest.category = productRequest.category;
    productDtoFromRequest.price = productRequest.suggestedPrice;
    productDtoFromRequest.sellerId = sellerId;
    return productDtoFromRequest;
  }

  public static Product createProductFromProductDto(ProductDto productDto) {
    return ProductFactory.createProduct(
        productDto.title,
        productDto.description,
        productDto.price,
        productDto.category,
        productDto.sellerId);
  }
}
