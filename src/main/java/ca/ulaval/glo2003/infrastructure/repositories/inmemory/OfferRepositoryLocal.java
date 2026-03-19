package ca.ulaval.glo2003.infrastructure.repositories.inmemory;

import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.infrastructure.repositories.OfferRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OfferRepositoryLocal implements OfferRepository {
  private final Map<String, List<Offer>> offers = new HashMap<>();

  @Override
  public void createOffer(Offer offer) {
    offers.computeIfAbsent(offer.getBuyer(), k -> new ArrayList<>()).add(offer);
  }

  @Override
  public boolean offerFromBuyerForPorductIdExists(String buyer, String productId) {
    if (!offers.containsKey(buyer)) return false;

    return offers.get(buyer).stream().anyMatch(offer -> offer.getProductId().equals(productId));
  }

  @Override
  public List<Offer> getOffersByProductId(String productId) {
    return offers.values().stream()
        .flatMap(List::stream)
        .filter(offer -> offer.getProductId().equals(productId))
        .toList();
  }

  @Override
  public void acceptOfferForProduct(String buyer, String productId) {
    offers.get(buyer).stream()
        .filter(offer -> offer.getProductId().equals(productId))
        .forEach(offer -> offer.setWinner(true));
  }
}
