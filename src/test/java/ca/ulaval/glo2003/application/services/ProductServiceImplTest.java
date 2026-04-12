package ca.ulaval.glo2003.application.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import ca.ulaval.glo2003.application.dtos.OfferHistoryItemDto;
import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.application.dtos.ProductFilterDto;
import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;
import ca.ulaval.glo2003.application.validators.ProductValidator;
import ca.ulaval.glo2003.application.validators.SellerValidator;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.OfferRepository;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;
import ca.ulaval.glo2003.entities.ProductRepository;
import ca.ulaval.glo2003.entities.Seller;
import ca.ulaval.glo2003.entities.SellerRepository;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.InvalidProductPriceException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductNotFoundException;
import ca.ulaval.glo2003.entities.exceptions.productexceptions.ProductNotOwnedBySellerException;
import ca.ulaval.glo2003.entities.exceptions.sellerexceptions.SellerNotFoundException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ProductServiceImplTest {
  @Mock private ProductRepository repository;
  @Mock private SellerRepository sellerRepository;
  @Mock private OfferRepository offerRepository;
  @Mock private SellerValidator sellerValidator;
  @Mock private ProductValidator productValidator;

  @InjectMocks private ProductServiceImpl service;

  @Test
  void givenValidProduct_whenCreatingProduct_thenRepositoryCreateIsCalled() {
    // Arrange
    ProductDto dto = new ProductDto();
    dto.title = "Phone";
    dto.description = "New phone";
    dto.price = 299.99;
    dto.category = ProductCategory.ELECTRONICS;

    // Act
    service.createProduct(dto, "seller-123");

    // Assert
    verify(repository).createProduct(any());
  }

  @Test
  void givenValidProduct_whenCreatingProduct_thenTitleIsSet() {
    // Arrange
    ProductDto dto = new ProductDto();
    dto.title = "Phone";
    dto.description = "New phone";
    dto.price = 299.99;
    dto.category = ProductCategory.ELECTRONICS;

    // Act
    Product result = service.createProduct(dto, "seller-123");

    // Assert
    assertThat(result.getTitle()).isEqualTo(dto.title);
  }

  @Test
  void givenValidProduct_whenCreatingProduct_thenDescriptionIsSet() {
    // Arrange
    ProductDto dto = new ProductDto();
    dto.title = "Phone";
    dto.description = "New phone";
    dto.price = 299.99;
    dto.category = ProductCategory.ELECTRONICS;

    // Act
    Product result = service.createProduct(dto, "seller-123");

    // Assert
    assertThat(result.getDescription()).isEqualTo(dto.description);
  }

  @Test
  void givenValidProduct_whenCreatingProduct_thenPriceIsSet() {
    // Arrange
    ProductDto dto = new ProductDto();
    dto.title = "Phone";
    dto.description = "New phone";
    dto.price = 299.99;
    dto.category = ProductCategory.ELECTRONICS;

    // Act
    Product result = service.createProduct(dto, "seller-123");

    // Assert
    assertThat(result.getPrice()).isEqualTo(dto.price);
  }

  @Test
  void givenValidProduct_whenCreatingProduct_thenCategoryIsSet() {
    // Arrange
    ProductDto dto = new ProductDto();
    dto.title = "Phone";
    dto.description = "New phone";
    dto.price = 299.99;
    dto.category = ProductCategory.ELECTRONICS;

    // Act
    Product result = service.createProduct(dto, "seller-123");

    // Assert
    assertThat(result.getCategory()).isEqualTo(dto.category);
  }

  @Test
  void givenValidProduct_whenCreatingProduct_thenProductShouldHaveUniqueId() {
    // Arrange
    ProductDto dto = new ProductDto();
    dto.title = "Phone";
    dto.description = "New phone";
    dto.price = 299.99;
    dto.category = ProductCategory.ELECTRONICS;

    // Act
    Product result = service.createProduct(dto, "seller-123");

    // Assert
    assertThat(result.getId()).isNotEmpty();
  }

  @Test
  void givenValidProduct_whenCreatingProduct_thenProductShouldHaveCreatedAt() {
    // Arrange
    ProductDto dto = new ProductDto();
    dto.title = "Phone";
    dto.description = "New phone";
    dto.price = 299.99;
    dto.category = ProductCategory.ELECTRONICS;

    // Act
    Product result = service.createProduct(dto, "seller-123");

    // Assert
    assertThat(result.getCreatedAt()).isNotNull();
  }

  @Test
  void givenPriceBelowMinimum_whenCreatingProduct_thenThrowInvalidProductPriceException() {
    // Arrange
    ProductDto dto = new ProductDto();
    dto.title = "Phone";
    dto.description = "New phone";
    dto.price = 0.5;
    dto.category = ProductCategory.ELECTRONICS;

    doThrow(new InvalidProductPriceException("")).when(productValidator).ensureValidPrice(dto);

    // Act & Assert
    assertThatThrownBy(() -> service.createProduct(dto, "seller-123"))
        .isInstanceOf(InvalidProductPriceException.class);
  }

  @Test
  void givenNonExistingSeller_whenCreatingProduct_thenThrowSellerNotFoundException() {
    // Arrange
    ProductDto dto = new ProductDto();
    dto.title = "Phone";
    dto.description = "New phone";
    dto.price = 299.99;
    dto.category = ProductCategory.ELECTRONICS;

    doThrow(new SellerNotFoundException("")).when(sellerValidator).ensureSellerExists("seller-123");

    // Act & Assert
    assertThatThrownBy(() -> service.createProduct(dto, "seller-123"))
        .isInstanceOf(SellerNotFoundException.class);
  }

  @Test
  void givenFilters_whenGettingProducts_thenReturnsMatchingProducts() {
    Product product1 = new Product("sOmEtHiNg", "desc", 10.0, ProductCategory.BEAUTY, "p1", "s1");
    Product product2 = new Product("Other", "desc", 25.0, ProductCategory.ELECTRONICS, "p2", "s1");

    ProductFilterDto filter = new ProductFilterDto();
    filter.title = "eth";
    filter.minPrice = 10.0;
    filter.maxPrice = 20.0;

    when(repository.getProducts()).thenReturn(java.util.List.of(product1, product2));
    when(sellerRepository.getSellerById("s1"))
        .thenReturn(new Seller("Seller", null, null, null, null, "s1", null));
    when(offerRepository.getOffersByProductId("p1")).thenReturn(java.util.List.of());

    java.util.List<ProductSummaryDto> result = service.getProducts(filter);

    assertThat(result).hasSize(1);
    assertThat(result.get(0).id).isEqualTo("p1");
  }

  @Test
  void givenOffers_whenGettingProducts_thenReturnsOfferStats() {
    Product product = new Product("Title", "desc", 10.0, ProductCategory.BEAUTY, "p1", "s1");
    product.setSold(true);
    ProductFilterDto filter = new ProductFilterDto();

    Offer offer1 = new Offer("p1", "buyer1", "message-1", 20.0);
    Offer offer2 = new Offer("p1", "buyer2", "message-2", 40.0);

    when(repository.getProducts()).thenReturn(java.util.List.of(product));
    when(sellerRepository.getSellerById("s1"))
        .thenReturn(new Seller("Seller", null, null, null, null, "s1", null));
    when(offerRepository.getOffersByProductId("p1")).thenReturn(java.util.List.of(offer1, offer2));

    java.util.List<ProductSummaryDto> result = service.getProducts(filter);

    assertThat(result).hasSize(1);
    assertThat(result.get(0).offersCount).isEqualTo(2);
    assertThat(result.get(0).avgOfferAmount).isEqualTo(30.0);
    assertThat(result.get(0).sold).isTrue();
  }

  @Test
  void givenProductWithNoOffers_whenGettingProduct_thenAvgOfferAmountIsNull() {
    Product product = new Product("Title", "desc", 10.0, ProductCategory.BEAUTY, "p1", "s1");

    when(repository.getProduct("p1")).thenReturn(product);
    when(sellerRepository.getSellerById("s1"))
        .thenReturn(new Seller("Seller", null, null, null, null, "s1", null));
    when(offerRepository.getOffersByProductId("p1")).thenReturn(java.util.List.of());

    ProductSummaryDto result = service.getProduct("p1");

    assertThat(result.offersCount).isEqualTo(0);
    assertThat(result.avgOfferAmount).isNull();
  }

  @Test
  void givenUnknownProduct_whenGettingProduct_thenThrowProductNotFoundException() {
    when(repository.getProduct("missing")).thenReturn(null);

    assertThatThrownBy(() -> service.getProduct("missing"))
        .isInstanceOf(ProductNotFoundException.class);
  }

  @Test
  void givenProductWithOffers_whenGettingOfferHistory_thenReturnsAllOffers() {
    Offer offer1 = new Offer("product-123", "buyer1", "msg", 20.0);
    Offer offer2 = new Offer("product-123", "buyer2", "msg", 40.0);
    when(offerRepository.getOffersByProductId("product-123"))
        .thenReturn(java.util.List.of(offer1, offer2));

    java.util.List<OfferHistoryItemDto> result =
        service.getOfferHistory("seller-123", "product-123");

    assertThat(result).hasSize(2);
  }

  @Test
  void givenProductWithNoOffers_whenGettingOfferHistory_thenReturnsEmptyList() {
    when(offerRepository.getOffersByProductId("product-123")).thenReturn(java.util.List.of());

    java.util.List<OfferHistoryItemDto> result =
        service.getOfferHistory("seller-123", "product-123");

    assertThat(result).isEmpty();
  }

  @Test
  void givenWinnerOffer_whenGettingOfferHistory_thenStatusIsWinner() {
    Offer offer = new Offer("product-123", "buyer1", "msg", 20.0);
    offer.setWinner(true);
    when(offerRepository.getOffersByProductId("product-123")).thenReturn(java.util.List.of(offer));

    java.util.List<OfferHistoryItemDto> result =
        service.getOfferHistory("seller-123", "product-123");

    assertThat(result.get(0).status).isEqualTo("winner");
  }

  @Test
  void givenPendingOffer_whenGettingOfferHistory_thenStatusIsPending() {
    Offer offer = new Offer("product-123", "buyer1", "msg", 20.0);
    when(offerRepository.getOffersByProductId("product-123")).thenReturn(java.util.List.of(offer));

    java.util.List<OfferHistoryItemDto> result =
        service.getOfferHistory("seller-123", "product-123");

    assertThat(result.get(0).status).isEqualTo("pending");
  }

  @Test
  void givenNonExistingProduct_whenGettingOfferHistory_thenThrowsProductNotFoundException() {
    doThrow(new ProductNotFoundException(""))
        .when(productValidator)
        .ensureProductExists("product-123");

    assertThatThrownBy(() -> service.getOfferHistory("seller-123", "product-123"))
        .isInstanceOf(ProductNotFoundException.class);
  }

  @Test
  void givenNonExistingSeller_whenGettingOfferHistory_thenThrowsSellerNotFoundException() {
    doThrow(new SellerNotFoundException("")).when(sellerValidator).ensureSellerExists("seller-123");

    assertThatThrownBy(() -> service.getOfferHistory("seller-123", "product-123"))
        .isInstanceOf(SellerNotFoundException.class);
  }

  @Test
  void
      givenSellerDoesNotOwnProduct_whenGettingOfferHistory_thenThrowsProductNotOwnedBySellerException() {
    doThrow(new ProductNotOwnedBySellerException(""))
        .when(productValidator)
        .ensureSellerOwnsProduct("seller-123", "product-123");

    assertThatThrownBy(() -> service.getOfferHistory("seller-123", "product-123"))
        .isInstanceOf(ProductNotOwnedBySellerException.class);
  }
}
