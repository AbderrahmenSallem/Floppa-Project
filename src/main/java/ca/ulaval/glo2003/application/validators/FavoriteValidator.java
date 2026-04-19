package ca.ulaval.glo2003.application.validators;

import ca.ulaval.glo2003.entities.FavoriteRepository;
import ca.ulaval.glo2003.entities.exceptions.favoriteexceptions.ProductAlreadyInFavoritesException;
import ca.ulaval.glo2003.entities.exceptions.favoriteexceptions.ProductNotInFavoritesException;

import jakarta.inject.Inject;

public class FavoriteValidator {

  @Inject private FavoriteRepository favoriteRepository;

  public void ensureProductNotAlreadyInFavorites(String buyerUsername, String productId) {
    if (favoriteRepository.isFavorite(buyerUsername, productId)) {
      throw new ProductAlreadyInFavoritesException(
          "Product " + productId + " is already in favorites for buyer " + buyerUsername);
    }
  }

  public void ensureProductInFavorites(String buyerUsername, String productId) {
    if (!favoriteRepository.isFavorite(buyerUsername, productId)) {
      throw new ProductNotInFavoritesException(
          "Product " + productId + " is not in favorites for buyer " + buyerUsername);
    }
  }
}
