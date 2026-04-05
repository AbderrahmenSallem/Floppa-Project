package ca.ulaval.glo2003.application.services;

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

    ProductSummaryDto summary = new ProductSummaryDto();
    summary.id = product.getId();
    summary.createdAt = product.getCreatedAt().toString();
    summary.title = product.getTitle();
    summary.description = product.getDescription();
    summary.suggestedPrice = product.getPrice();
    summary.category = product.getCategory();
    summary.sellerId = product.getSellerId();
    summary.sellerName = seller == null ? null : seller.getName();
    summary.offersCount = offers.size();
    summary.avgOfferAmount =
        offers.isEmpty() ? null : offers.stream().mapToDouble(Offer::getAmount).average().orElse(0);
    summary.sold = product.isSold();
    return summary;
  }
}
