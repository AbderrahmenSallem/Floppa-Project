package ca.ulaval.glo2003.api.responses;

import ca.ulaval.glo2003.entities.Offer;
import jakarta.json.bind.annotation.JsonbPropertyOrder;

@JsonbPropertyOrder({"username", "createdAt", "amount", "message"})
public class OfferItemResponse {
    public String username;
    public String createdAt;
    public Double amount;
    public String message;

    public static OfferItemResponse from(Offer offer) {
        OfferItemResponse response = new OfferItemResponse();
        response.username = offer.getBuyer();
        response.createdAt = offer.getCreatedAt().toString();
        response.amount = offer.getAmount();
        response.message = offer.getMessage();
        return response;
    }
}
