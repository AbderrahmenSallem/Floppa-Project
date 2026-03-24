package ca.ulaval.glo2003.application.dtos;

import ca.ulaval.glo2003.entities.ProductCategory;

public class ProductSummaryDto {
  public String id;
  public String createdAt;
  public String title;
  public String description;
  public double suggestedPrice;
  public ProductCategory category;
  public String sellerId;
  public String sellerName;
  public int offersCount;
  public Double avgOfferAmount;
  public boolean sold;
}
