package ca.ulaval.glo2003.api.responses;

import ca.ulaval.glo2003.application.dtos.OfferHistoryItemDto;

import java.util.List;

public class OffersHistoryResponse {

  public String productId;
  public List<OfferItemResponse> offers;

  public static class OfferItemResponse {
    public String buyer;
    public double amount;
    public String message;
    public String createdAt;
    public String status;
  }

  public static OffersHistoryResponse from(String productId, List<OfferHistoryItemDto> dtos) {
    OffersHistoryResponse response = new OffersHistoryResponse();
    response.productId = productId;
    response.offers =
        dtos.stream()
            .map(
                dto -> {
                  OfferItemResponse item = new OfferItemResponse();
                  item.buyer = dto.buyer;
                  item.amount = dto.amount;
                  item.message = dto.message;
                  item.createdAt = dto.createdAt;
                  item.status = dto.status;
                  return item;
                })
            .toList();
    return response;
  }
}
