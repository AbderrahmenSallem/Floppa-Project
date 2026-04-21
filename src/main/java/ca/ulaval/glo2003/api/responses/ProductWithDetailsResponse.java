package ca.ulaval.glo2003.api.responses;

import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;

import jakarta.json.bind.annotation.JsonbPropertyOrder;

@JsonbPropertyOrder({
  "id",
  "createdAt",
  "title",
  "description",
  "suggestedPrice",
  "category",
  "saleStatus",
  "seller",
  "offers"
})
public class ProductWithDetailsResponse {

  public String id;
  public String createdAt;
  public String title;
  public String description;
  public double suggestedPrice;
  public String category;
  public String saleStatus;
  public SellerSummaryResponse seller;
  public OfferStatsResponse offers;

  public static ProductWithDetailsResponse from(ProductSummaryDto dto) {
    ProductWithDetailsResponse response = new ProductWithDetailsResponse();
    response.id = dto.id;
    response.createdAt = dto.createdAt;
    response.title = dto.title;
    response.description = dto.description;
    response.suggestedPrice = dto.suggestedPrice;
    response.category = dto.category == null ? null : dto.category.name().toLowerCase();
    response.saleStatus = ProductResponse.saleStatusFrom(dto.sold);
    response.seller = SellerSummaryResponse.from(dto);
    response.offers = OfferStatsResponse.from(dto);
    return response;
  }
}
