package ca.ulaval.glo2003.api.responses;

import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;

import java.util.List;

public class FavoritesResponse {

  public List<ProductWithDetailsResponse> products;

  public static FavoritesResponse from(List<ProductSummaryDto> dtos) {
    FavoritesResponse response = new FavoritesResponse();
    response.products = dtos.stream().map(ProductWithDetailsResponse::from).toList();
    return response;
  }
}
