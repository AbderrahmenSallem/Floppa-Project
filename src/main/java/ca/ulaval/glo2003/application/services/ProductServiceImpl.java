package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.api.assemblers.ProductAssembler;
import ca.ulaval.glo2003.application.dtos.OfferHistoryItemDto;
import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.application.dtos.ProductFilterDto;
import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;
import ca.ulaval.glo2003.application.validators.ProductValidator;
import ca.ulaval.glo2003.application.validators.SellerValidator;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.OfferRepository;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductRepository;
import ca.ulaval.glo2003.entities.Seller;
import ca.ulaval.glo2003.entities.SellerRepository;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductNotFoundException;

import jakarta.inject.Inject;

import java.util.List;

public class ProductServiceImpl {

  @Inject private ProductRepository repository;
  @Inject private SellerRepository sellerRepository;
  @Inject private OfferRepository offerRepository;
  @Inject private SellerValidator sellerValidator;
  @Inject private ProductValidator productValidator;

  public Product createProduct(ProductDto dto, String sellerId) {
    sellerValidator.ensureSellerExists(sellerId);
    productValidator.ensureValidPrice(dto);
    Product product = ProductAssembler.createProductFromProductDto(dto);
    repository.createProduct(product);
    return product;
  }

  public List<ProductSummaryDto> getProducts(ProductFilterDto filter) {
    return repository.getProducts().stream()
        .filter(product -> matchesSeller(product, filter))
        .filter(product -> matchesTitle(product, filter))
        .filter(product -> matchesCategory(product, filter))
        .filter(product -> matchesMinPrice(product, filter))
        .filter(product -> matchesMaxPrice(product, filter))
        .map(this::createSummary)
        .toList();
  }

  public ProductSummaryDto getProduct(String productId) {
    Product product = repository.getProduct(productId);
    if (product == null) {
      throw new ProductNotFoundException("Product not found");
    }
    return createSummary(product);
  }

  private boolean matchesSeller(Product product, ProductFilterDto filter) {
    if (filter.sellerId == null || filter.sellerId.isBlank()) {
      return true;
    }
    return product.getSellerId().equals(filter.sellerId);
  }

  private boolean matchesTitle(Product product, ProductFilterDto filter) {
    if (filter.title == null || filter.title.isBlank()) {
      return true;
    }
    return product.getTitle().toLowerCase().contains(filter.title.toLowerCase());
  }

  private boolean matchesCategory(Product product, ProductFilterDto filter) {
    if (filter.category == null) {
      return true;
    }
    return product.getCategory().equals(filter.category);
  }

  private boolean matchesMinPrice(Product product, ProductFilterDto filter) {
    if (filter.minPrice == null) {
      return true;
    }
    return product.getPrice() >= filter.minPrice;
  }

  private boolean matchesMaxPrice(Product product, ProductFilterDto filter) {
    if (filter.maxPrice == null) {
      return true;
    }
    return product.getPrice() <= filter.maxPrice;
  }

  public List<OfferHistoryItemDto> getOfferHistory(String sellerId, String productId) {
    productValidator.ensureProductExists(productId);
    sellerValidator.ensureSellerExists(sellerId);
    productValidator.ensureSellerOwnsProduct(sellerId, productId);
    List<Offer> offers = offerRepository.getOffersByProductId(productId);
    return offers.stream()
        .map(
            offer -> {
              OfferHistoryItemDto dto = new OfferHistoryItemDto();
              dto.buyer = offer.getBuyer();
              dto.amount = offer.getAmount();
              dto.message = offer.getMessage();
              dto.createdAt = offer.getCreatedAt().toString();
              dto.status = offer.getWinner() ? "winner" : "pending";
              return dto;
            })
        .toList();
  }

  private ProductSummaryDto createSummary(Product product) {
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
