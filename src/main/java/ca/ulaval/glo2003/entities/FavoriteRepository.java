package ca.ulaval.glo2003.entities;

import java.util.List;

public interface FavoriteRepository {
  void addFavorite(String buyerUsername, String productId);

  void removeFavorite(String buyerUsername, String productId);

  boolean isFavorite(String buyerUsername, String productId);

  List<String> getFavoriteProductIds(String buyerUsername);
}
