package ca.ulaval.glo2003.entities;

import java.time.Instant;

public class Offer {
  private final String message;
  private final double amount;
  private final String productId;
  private final String buyer;
  private final Instant createdAt;

  public Offer(String productId, String buyer, String message, double amount) {
    this.productId = productId;
    this.buyer = buyer;
    this.message = message;
    this.amount = amount;
    this.createdAt = Instant.now();
  }

  public String getMessage() {
    return message;
  }

  public double getAmount() {
    return amount;
  }

  public String getProductId() {
    return productId;
  }

  public String getBuyer() {
    return buyer;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }
}
