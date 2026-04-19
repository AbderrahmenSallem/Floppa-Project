package ca.ulaval.glo2003.application.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;
import ca.ulaval.glo2003.application.validators.FavoriteValidator;
import ca.ulaval.glo2003.application.validators.ProductValidator;
import ca.ulaval.glo2003.entities.FavoriteRepository;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.OfferRepository;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;
import ca.ulaval.glo2003.entities.ProductRepository;
import ca.ulaval.glo2003.entities.Seller;
import ca.ulaval.glo2003.entities.SellerRepository;
import ca.ulaval.glo2003.entities.exceptions.favoriteexceptions.ProductAlreadyInFavoritesException;
import ca.ulaval.glo2003.entities.exceptions.favoriteexceptions.ProductNotInFavoritesException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductNotFoundException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

@ExtendWith(MockitoExtension.class)
class FavoriteServiceImplTest {

  private static final String BUYER = "alice";
  private static final String PRODUCT_ID = "product-1";

  @Mock private FavoriteRepository favoriteRepository;
  @Mock private ProductRepository productRepository;
  @Mock private SellerRepository sellerRepository;
  @Mock private OfferRepository offerRepository;
  @Mock private ProductValidator productValidator;
  @Mock private FavoriteValidator favoriteValidator;

  @InjectMocks private FavoriteServiceImpl service;

  @Test
  void givenValidRequest_whenAddingFavorite_thenRepositoryAddIsCalled() {
    service.addFavorite(BUYER, PRODUCT_ID);

    verify(favoriteRepository).addFavorite(BUYER, PRODUCT_ID);
  }

  @Test
  void givenValidRequest_whenAddingFavorite_thenProductExistenceIsChecked() {
    service.addFavorite(BUYER, PRODUCT_ID);

    verify(productValidator).ensureProductExists(PRODUCT_ID);
  }

  @Test
  void givenProductNotExists_whenAddingFavorite_thenThrowProductNotFoundException() {
    doThrow(new ProductNotFoundException("not found"))
        .when(productValidator)
        .ensureProductExists(PRODUCT_ID);

    assertThatThrownBy(() -> service.addFavorite(BUYER, PRODUCT_ID))
        .isInstanceOf(ProductNotFoundException.class);
  }

  @Test
  void
      givenProductAlreadyInFavorites_whenAddingFavorite_thenThrowProductAlreadyInFavoritesException() {
    doThrow(new ProductAlreadyInFavoritesException("already exists"))
        .when(favoriteValidator)
        .ensureProductNotAlreadyInFavorites(BUYER, PRODUCT_ID);

    assertThatThrownBy(() -> service.addFavorite(BUYER, PRODUCT_ID))
        .isInstanceOf(ProductAlreadyInFavoritesException.class);
  }

  @Test
  void givenValidRequest_whenRemovingFavorite_thenRepositoryRemoveIsCalled() {
    service.removeFavorite(BUYER, PRODUCT_ID);

    verify(favoriteRepository).removeFavorite(BUYER, PRODUCT_ID);
  }

  @Test
  void givenProductNotExists_whenRemovingFavorite_thenThrowProductNotFoundException() {
    doThrow(new ProductNotFoundException("not found"))
        .when(productValidator)
        .ensureProductExists(PRODUCT_ID);

    assertThatThrownBy(() -> service.removeFavorite(BUYER, PRODUCT_ID))
        .isInstanceOf(ProductNotFoundException.class);
  }

  @Test
  void givenProductNotInFavorites_whenRemovingFavorite_thenThrowProductNotInFavoritesException() {
    doThrow(new ProductNotInFavoritesException("not in favorites"))
        .when(favoriteValidator)
        .ensureProductInFavorites(BUYER, PRODUCT_ID);

    assertThatThrownBy(() -> service.removeFavorite(BUYER, PRODUCT_ID))
        .isInstanceOf(ProductNotInFavoritesException.class);
  }

  @Test
  void givenBuyerWithFavorites_whenGettingFavorites_thenReturnProductSummaries() {
    Product product =
        new Product("Phone", "desc", 100.0, ProductCategory.ELECTRONICS, PRODUCT_ID, "seller-1");
    Seller seller = new Seller("John", null, null, null, null, "seller-1", null);

    when(favoriteRepository.getFavoriteProductIds(BUYER)).thenReturn(List.of(PRODUCT_ID));
    when(productRepository.getProduct(PRODUCT_ID)).thenReturn(product);
    when(sellerRepository.getSellerById("seller-1")).thenReturn(seller);
    when(offerRepository.getOffersByProductId(PRODUCT_ID)).thenReturn(List.of());

    List<ProductSummaryDto> result = service.getFavorites(BUYER);

    assertThat(result).hasSize(1);
    assertThat(result.get(0).id).isEqualTo(PRODUCT_ID);
    assertThat(result.get(0).title).isEqualTo("Phone");
    assertThat(result.get(0).sellerName).isEqualTo("John");
  }

  @Test
  void givenBuyerWithNoFavorites_whenGettingFavorites_thenReturnEmptyList() {
    when(favoriteRepository.getFavoriteProductIds(BUYER)).thenReturn(List.of());

    List<ProductSummaryDto> result = service.getFavorites(BUYER);

    assertThat(result).isEmpty();
  }

  @Test
  void givenFavoriteWithOffers_whenGettingFavorites_thenReturnOfferStats() {
    Product product =
        new Product("Phone", "desc", 100.0, ProductCategory.ELECTRONICS, PRODUCT_ID, "seller-1");
    Offer offer1 = new Offer(PRODUCT_ID, "buyer1", "message one", 120.0);
    Offer offer2 = new Offer(PRODUCT_ID, "buyer2", "message two", 140.0);

    when(favoriteRepository.getFavoriteProductIds(BUYER)).thenReturn(List.of(PRODUCT_ID));
    when(productRepository.getProduct(PRODUCT_ID)).thenReturn(product);
    when(sellerRepository.getSellerById("seller-1")).thenReturn(null);
    when(offerRepository.getOffersByProductId(PRODUCT_ID)).thenReturn(List.of(offer1, offer2));

    List<ProductSummaryDto> result = service.getFavorites(BUYER);

    assertThat(result.get(0).offersCount).isEqualTo(2);
    assertThat(result.get(0).avgOfferAmount).isEqualTo(130.0);
  }
}
