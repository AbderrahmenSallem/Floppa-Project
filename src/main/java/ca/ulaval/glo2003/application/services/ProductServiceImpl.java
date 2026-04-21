package ca.ulaval.glo2003.application.services;

import ca.ulaval.glo2003.application.assemblers.OfferHistoryAssembler;
import ca.ulaval.glo2003.application.assemblers.ProductSummaryAssembler;
import ca.ulaval.glo2003.application.dtos.OfferHistoryItemDto;
import ca.ulaval.glo2003.application.dtos.ProductFilterDto;
import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;
import ca.ulaval.glo2003.application.filters.ProductFilter;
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

  public Product createProduct(Product product, String sellerId) {
    sellerValidator.ensureSellerExists(sellerId);
    productValidator.ensureValidPrice(product);
    repository.createProduct(product);
    return product;
  }

  public List<ProductSummaryDto> getProducts(ProductFilterDto filter) {
    return repository.getProducts().stream()
        .filter(product -> ProductFilter.matches(product, filter))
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

  public List<OfferHistoryItemDto> getOfferHistory(String sellerId, String productId) {
    productValidator.ensureProductExists(productId);
    sellerValidator.ensureSellerExists(sellerId);
    productValidator.ensureSellerOwnsProduct(sellerId, productId);
    return offerRepository.getOffersByProductId(productId).stream()
        .map(OfferHistoryAssembler::toDto)
        .toList();
  }

  private ProductSummaryDto createSummary(Product product) {
    Seller seller = sellerRepository.getSellerById(product.getSellerId());
    List<Offer> offers = offerRepository.getOffersByProductId(product.getId());
    return ProductSummaryAssembler.toDto(product, seller, offers);
  }
}
