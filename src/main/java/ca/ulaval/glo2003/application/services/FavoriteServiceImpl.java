package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.application.assemblers.ProductSummaryAssembler;
import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;
import ca.ulaval.glo2003.application.validators.FavoriteValidator;
import ca.ulaval.glo2003.application.validators.ProductValidator;
import ca.ulaval.glo2003.entities.FavoriteRepository;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.OfferRepository;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductRepository;
import ca.ulaval.glo2003.entities.Seller;
import ca.ulaval.glo2003.entities.SellerRepository;

import jakarta.inject.Inject;

import java.util.List;

public class FavoriteServiceImpl {

  @Inject private FavoriteRepository favoriteRepository;
  @Inject private ProductRepository productRepository;
  @Inject private SellerRepository sellerRepository;
  @Inject private OfferRepository offerRepository;
  @Inject private ProductValidator productValidator;
  @Inject private FavoriteValidator favoriteValidator;

  public void addFavorite(String buyerUsername, String productId) {
    productValidator.ensureProductExists(productId);
    favoriteValidator.ensureProductNotAlreadyInFavorites(buyerUsername, productId);
    favoriteRepository.addFavorite(buyerUsername, productId);
  }

  public void removeFavorite(String buyerUsername, String productId) {
    productValidator.ensureProductExists(productId);
    favoriteValidator.ensureProductInFavorites(buyerUsername, productId);
    favoriteRepository.removeFavorite(buyerUsername, productId);
  }

  public List<ProductSummaryDto> getFavorites(String buyerUsername) {
    List<String> productIds = favoriteRepository.getFavoriteProductIds(buyerUsername);
    return productIds.stream().map(this::createSummary).toList();
  }

  private ProductSummaryDto createSummary(String productId) {
    Product product = productRepository.getProduct(productId);
    Seller seller = sellerRepository.getSellerById(product.getSellerId());
    List<Offer> offers = offerRepository.getOffersByProductId(product.getId());
    return ProductSummaryAssembler.toDto(product, seller, offers);
  }
}
