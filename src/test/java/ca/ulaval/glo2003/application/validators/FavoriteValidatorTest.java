package ca.ulaval.glo2003.application.validators;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

import ca.ulaval.glo2003.entities.FavoriteRepository;
import ca.ulaval.glo2003.entities.exceptions.favoriteexceptions.ProductAlreadyInFavoritesException;
import ca.ulaval.glo2003.entities.exceptions.favoriteexceptions.ProductNotInFavoritesException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class FavoriteValidatorTest {

  private static final String BUYER = "alice";
  private static final String PRODUCT_ID = "product-1";

  @Mock private FavoriteRepository favoriteRepository;

  @InjectMocks private FavoriteValidator favoriteValidator;

  @Test
  void givenProductAlreadyInFavorites_whenEnsuringNotAlreadyInFavorites_thenThrow() {
    when(favoriteRepository.isFavorite(BUYER, PRODUCT_ID)).thenReturn(true);

    assertThatThrownBy(
            () -> favoriteValidator.ensureProductNotAlreadyInFavorites(BUYER, PRODUCT_ID))
        .isInstanceOf(ProductAlreadyInFavoritesException.class);
  }

  @Test
  void givenProductNotInFavorites_whenEnsuringNotAlreadyInFavorites_thenNoException() {
    when(favoriteRepository.isFavorite(BUYER, PRODUCT_ID)).thenReturn(false);

    favoriteValidator.ensureProductNotAlreadyInFavorites(BUYER, PRODUCT_ID);
  }

  @Test
  void givenProductNotInFavorites_whenEnsuringProductInFavorites_thenThrow() {
    when(favoriteRepository.isFavorite(BUYER, PRODUCT_ID)).thenReturn(false);

    assertThatThrownBy(() -> favoriteValidator.ensureProductInFavorites(BUYER, PRODUCT_ID))
        .isInstanceOf(ProductNotInFavoritesException.class);
  }

  @Test
  void givenProductInFavorites_whenEnsuringProductInFavorites_thenNoException() {
    when(favoriteRepository.isFavorite(BUYER, PRODUCT_ID)).thenReturn(true);

    favoriteValidator.ensureProductInFavorites(BUYER, PRODUCT_ID);
  }
}
