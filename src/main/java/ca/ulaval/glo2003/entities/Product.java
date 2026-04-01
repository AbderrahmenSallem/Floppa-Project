package ca.ulaval.glo2003.entities;

import java.time.Instant;

public class Product {

  private final String title;
  private final String description;
  private final double price;
  private final ProductCategory category;
  private final String id;
  private final Instant createdAt;
  private final String sellerId;
  private Boolean sold = false;

  public Product(
      String title,
      String description,
      double price,
      ProductCategory category,
      String id,
      String sellerId) {
    this.title = title;
    this.description = description;
    this.price = price;
    this.category = category;
    this.id = id;
    this.createdAt = Instant.now();
    this.sellerId = sellerId;
  }

  public String getTitle() {
    return title;
  }

  public String getDescription() {
    return description;
  }

  public double getPrice() {
    return price;
  }

  public ProductCategory getCategory() {
    return category;
  }

  public String getId() {
    return id;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public String getSellerId() {
    return sellerId;
  }

  public Boolean isSold() {
    return sold;
  }

  public void setSold(Boolean sold) {
    this.sold = sold;
  }
}
