package ca.ulaval.glo2003.api.responses;

import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;

import java.util.List;

public class ProductsResponse {

  public List<ProductWithDetailsResponse> products;

  public static ProductsResponse from(List<ProductSummaryDto> dtos) {
    ProductsResponse response = new ProductsResponse();
    response.products = dtos.stream().map(ProductWithDetailsResponse::from).toList();
    return response;
  }
}
