package ca.ulaval.glo2003.infrastructure.repositories.inmemory;

import ca.ulaval.glo2003.entities.FavoriteRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FavoriteRepositoryLocal implements FavoriteRepository {

  private final Map<String, List<String>> favorites = new HashMap<>();

  @Override
  public void addFavorite(String buyerUsername, String productId) {
    favorites.computeIfAbsent(buyerUsername, k -> new ArrayList<>()).add(productId);
  }

  @Override
  public void removeFavorite(String buyerUsername, String productId) {
    if (favorites.containsKey(buyerUsername)) {
      favorites.get(buyerUsername).remove(productId);
    }
  }

  @Override
  public boolean isFavorite(String buyerUsername, String productId) {
    if (!favorites.containsKey(buyerUsername)) return false;
    return favorites.get(buyerUsername).contains(productId);
  }

  @Override
  public List<String> getFavoriteProductIds(String buyerUsername) {
    return favorites.getOrDefault(buyerUsername, new ArrayList<>());
  }
}
