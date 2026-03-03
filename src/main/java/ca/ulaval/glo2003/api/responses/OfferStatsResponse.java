package ca.ulaval.glo2003.api.responses;

import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;

public class OfferStatsResponse {
  public int offersCount;
  public Double avgAmount;

  public static OfferStatsResponse from(ProductSummaryDto dto) {
    OfferStatsResponse response = new OfferStatsResponse();
    response.offersCount = dto.offersCount;
    response.avgAmount = dto.avgOfferAmount;
    return response;
  }
}
