package ca.ulaval.glo2003.api.responses;

import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.Product;

import jakarta.json.bind.annotation.JsonbNillable;
import jakarta.json.bind.annotation.JsonbPropertyOrder;

import java.util.List;

@JsonbNillable
@JsonbPropertyOrder({
  "id",
  "createdAt",
  "title",
  "description",
  "suggestedPrice",
  "category",
  "saleStatus",
  "selectedOffer",
  "offers"
})
public class ProductResponse {

  private static final String SALE_STATUS_SOLD = "sold";
  private static final String SALE_STATUS_ONGOING = "ongoing";
  public String id;
  public String createdAt;
  public String title;
  public String description;
  public double suggestedPrice;
  public String category;
  public String saleStatus;
  public SelectedOfferResponse selectedOffer;
  public OfferResponse offers;

  public static ProductResponse from(Product product) {
    ProductResponse response = new ProductResponse();
    response.id = product.getId();
    response.createdAt = product.getCreatedAt().toString();
    response.title = product.getTitle();
    response.description = product.getDescription();
    response.suggestedPrice = product.getPrice();
    response.category = product.getCategory().toString();
    response.saleStatus = saleStatusFrom(product.isSold());
    return response;
  }

  public static ProductResponse from(Product product, List<Offer> offers) {
    ProductResponse response = new ProductResponse();
    response.id = product.getId();
    response.createdAt = product.getCreatedAt().toString();
    response.title = product.getTitle();
    response.description = product.getDescription();
    response.suggestedPrice = product.getPrice();
    response.category = product.getCategory().toString();
    response.saleStatus = saleStatusFrom(product.isSold());
    if (!product.isSold()) {
      response.selectedOffer = null;
    } else {
      Offer winningOffer = offers.stream().filter(Offer::getWinner).findFirst().orElse(null);
      response.selectedOffer =
          winningOffer == null ? null : SelectedOfferResponse.from(winningOffer);
    }
    response.offers = OfferResponse.from(offers);
    return response;
  }

  public static String saleStatusFrom(boolean sold) {
    return sold ? SALE_STATUS_SOLD : SALE_STATUS_ONGOING;
  }
}
