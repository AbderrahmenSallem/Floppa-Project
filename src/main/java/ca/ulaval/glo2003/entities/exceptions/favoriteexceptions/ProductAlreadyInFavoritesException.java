package ca.ulaval.glo2003.entities.exceptions.favoriteexceptions;

public class ProductAlreadyInFavoritesException extends FavoriteException {
  public ProductAlreadyInFavoritesException(String message) {
    super(message);
  }
}
