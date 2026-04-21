package ca.ulaval.glo2003.api.responses;

import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;

public class SellerSummaryResponse {

  public String id;
  public String name;

  public static SellerSummaryResponse from(ProductSummaryDto dto) {
    SellerSummaryResponse response = new SellerSummaryResponse();
    response.id = dto.sellerId;
    response.name = dto.sellerName;
    return response;
  }
}
