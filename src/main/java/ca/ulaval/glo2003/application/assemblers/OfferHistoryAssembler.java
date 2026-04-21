package ca.ulaval.glo2003.application.assemblers;

import ca.ulaval.glo2003.application.dtos.OfferHistoryItemDto;
import ca.ulaval.glo2003.entities.Offer;

public class OfferHistoryAssembler {

  private static final String STATUS_WINNER = "winner";
  private static final String STATUS_PENDING = "pending";

  public static OfferHistoryItemDto toDto(Offer offer) {
    OfferHistoryItemDto dto = new OfferHistoryItemDto();
    dto.buyer = offer.getBuyer();
    dto.amount = offer.getAmount();
    dto.message = offer.getMessage();
    dto.createdAt = offer.getCreatedAt().toString();
    dto.status = offer.getWinner() ? STATUS_WINNER : STATUS_PENDING;
    return dto;
  }
}
