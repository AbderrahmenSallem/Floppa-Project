package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.application.assemblers.ProductAssembler;
import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.application.dtos.ProductFilterDto;
import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.Seller;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.InvalidProductPriceException;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.ProductNotFoundException;
import ca.ulaval.glo2003.entities.exceptions.sellerExceptions.SellerNotFoundException;
import ca.ulaval.glo2003.infrastructure.repositories.IOfferRepository;
import ca.ulaval.glo2003.infrastructure.repositories.IProductRepository;
import ca.ulaval.glo2003.infrastructure.repositories.ISellerRepository;

import jakarta.inject.Inject;

import java.util.List;

public class ProductService implements IProductService {

  private static final double MIN_PRODUCT_PRICE = 1;

  @Inject private IProductRepository repository;
  @Inject private ISellerRepository sellerRepository;
  @Inject private IOfferRepository offerRepository;

  @Override
  public Product createProduct(ProductDto dto, String sellerId) {
    ensureSellerExists(sellerId);
    ensureValidProductCreationParams(dto);
    Product product = ProductAssembler.createProductFromProductDto(dto);
    repository.createProduct(product);
    return product;
  }

  @Override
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

  @Override
  public ProductSummaryDto getProduct(String productId) {
    Product product = repository.getProduct(productId);
    if (product == null) {
      throw new ProductNotFoundException("Product not found");
    }
    return createSummary(product);
  }

  private void ensureValidProductCreationParams(ProductDto dto) {
    if (dto.price < MIN_PRODUCT_PRICE) {
      throw new InvalidProductPriceException("Price must be at least " + MIN_PRODUCT_PRICE);
    }
  }

  private void ensureSellerExists(String sellerId) {
    if (!sellerRepository.sellerExists(sellerId)) {
      throw new SellerNotFoundException("Seller not found");
    }
  }

  private boolean matchesSeller(Product product, ProductFilterDto filter) {
    return filter.sellerId == null || filter.sellerId.isBlank()
        ? true
        : product.getSellerId().equals(filter.sellerId);
  }

  private boolean matchesTitle(Product product, ProductFilterDto filter) {
    if (filter.title == null || filter.title.isBlank()) {
      return true;
    }
    return product.getTitle().toLowerCase().contains(filter.title.toLowerCase());
  }

  private boolean matchesCategory(Product product, ProductFilterDto filter) {
    return filter.category == null ? true : product.getCategory().equals(filter.category);
  }

  private boolean matchesMinPrice(Product product, ProductFilterDto filter) {
    return filter.minPrice == null ? true : product.getPrice() >= filter.minPrice;
  }

  private boolean matchesMaxPrice(Product product, ProductFilterDto filter) {
    return filter.maxPrice == null ? true : product.getPrice() <= filter.maxPrice;
  }

  private ProductSummaryDto createSummary(Product product) {
    Seller seller = sellerRepository.getSellerById(product.getSellerId());
    List<Offer> offers = offerRepository.getOffersForProductId(product.getId());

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
    return summary;
  }
}
