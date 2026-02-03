package ca.ulaval.glo2003.application.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;
import ca.ulaval.glo2003.entities.exceptions.productExceptions.InvalidProductPriceException;
import ca.ulaval.glo2003.entities.exceptions.sellerExceptions.SellerNotFoundException;
import ca.ulaval.glo2003.infrastructure.repositories.IProductRepository;
import ca.ulaval.glo2003.infrastructure.repositories.ISellerRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
  @Mock private IProductRepository repository;
  @Mock private ISellerRepository sellerRepository;

  @InjectMocks private ProductService service;

  @Test
  void givenValidProduct_whenCreatingProduct_thenRepositoryCreateIsCalled() {
    // Arrange
    ProductDto dto = new ProductDto();
    dto.title = "Phone";
    dto.description = "New phone";
    dto.price = 299.99;
    dto.category = ProductCategory.ELECTRONICS;

    when(sellerRepository.sellerExists("seller-123")).thenReturn(true);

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

    when(sellerRepository.sellerExists("seller-123")).thenReturn(true);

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

    when(sellerRepository.sellerExists("seller-123")).thenReturn(true);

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

    when(sellerRepository.sellerExists("seller-123")).thenReturn(true);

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

    when(sellerRepository.sellerExists("seller-123")).thenReturn(true);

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

    when(sellerRepository.sellerExists("seller-123")).thenReturn(true);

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

    when(sellerRepository.sellerExists("seller-123")).thenReturn(true);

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

    when(sellerRepository.sellerExists("seller-123")).thenReturn(true);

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

    when(sellerRepository.sellerExists("seller-123")).thenReturn(false);

    // Act & Assert
    assertThatThrownBy(() -> service.createProduct(dto, "seller-123"))
        .isInstanceOf(SellerNotFoundException.class);
  }
}
