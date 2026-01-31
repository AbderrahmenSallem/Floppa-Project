package ca.ulaval.glo2003.api.responses;

import ca.ulaval.glo2003.entities.Product;
import jakarta.json.bind.annotation.JsonbPropertyOrder;

@JsonbPropertyOrder({
        "id",
        "createdAt",
        "title",
        "description",
        "suggestedPrice",
        "category"
})

public class ProductResponse {
  public String id;
  public String createdAt;
  public String title;
  public String description;
  public double suggestedPrice;
  public String category;

  public static ProductResponse from(Product product) {
    ProductResponse response = new ProductResponse();
    response.id = product.getId();
    response.createdAt = product.getCreatedAt().toString();
    response.title = product.getTitle();
    response.description = product.getDescription();
    response.suggestedPrice = product.getPrice();
    response.category = product.getCategory().toString();
    return response;
  }
}
