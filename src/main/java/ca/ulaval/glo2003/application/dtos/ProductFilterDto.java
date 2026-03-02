package ca.ulaval.glo2003.application.dtos;

import ca.ulaval.glo2003.entities.ProductCategory;

public class ProductFilterDto {
  public String sellerId;
  public String title;
  public ProductCategory category;
  public Double minPrice;
  public Double maxPrice;
}
