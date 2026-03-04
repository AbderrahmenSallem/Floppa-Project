package ca.ulaval.glo2003.entities.factories;

import ca.ulaval.glo2003.entities.Offer;

public class OfferFactory {

  public static Offer createOffer(String productId, String buyer, String message, double amount) {
    return new Offer(productId, buyer, message, amount);
  }
}
