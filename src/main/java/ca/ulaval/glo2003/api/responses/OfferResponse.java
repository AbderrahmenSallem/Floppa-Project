package ca.ulaval.glo2003.api.responses;

import ca.ulaval.glo2003.entities.Offer;
import jakarta.json.bind.annotation.JsonbNillable;
import jakarta.json.bind.annotation.JsonbPropertyOrder;

import java.util.ArrayList;
import java.util.List;

@JsonbNillable
@JsonbPropertyOrder({"count", "avgAmount", "minAmount", "maxAmount", "items"})
public class OfferResponse {
    public int count;
    public Double avgAmount = null;
    public Double minAmount = null;
    public Double maxAmount = null;
    public List<OfferItemResponse> items = new ArrayList<>();

    public static OfferResponse from(List<Offer> offers) {
        OfferResponse response = new OfferResponse();

        if (offers.isEmpty()) {
            return response;
        }

        response.count = offers.size();
        response.items = offers.stream()
                .map(OfferItemResponse::from)
                .toList();

        response.avgAmount = offers.stream().mapToDouble(Offer::getAmount).average().getAsDouble();
        response.minAmount = offers.stream().mapToDouble(Offer::getAmount).min().getAsDouble();
        response.maxAmount = offers.stream().mapToDouble(Offer::getAmount).max().getAsDouble();

        return response;
    }
}
