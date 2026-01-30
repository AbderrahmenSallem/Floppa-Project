package ca.ulaval.glo2003.application.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import ca.ulaval.glo2003.application.dtos.ProductDto;
import ca.ulaval.glo2003.application.repositories.IProductRepository;
import ca.ulaval.glo2003.application.repositories.ISellerRepository;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;
import ca.ulaval.glo2003.entities.exceptions.InvalidProductPriceException;
import ca.ulaval.glo2003.entities.exceptions.SellerNotFoundException;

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
    void createProduct_whenValidProduct_shouldCreateProduct() {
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
        verify(repository).createProduct(any());
        assertThat(result.getTitle()).isEqualTo(dto.title);
        assertThat(result.getDescription()).isEqualTo(dto.description);
        assertThat(result.getPrice()).isEqualTo(dto.price);
        assertThat(result.getCategory()).isEqualTo(dto.category);
    }

    @Test
    void createProduct_whenValidProduct_shouldHaveUniqueId() {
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
        verify(repository).createProduct(any());
        assertThat(result.getId()).isNotNull().isNotEmpty();
    }

    @Test
    void createProduct_whenValidProduct_shouldHaveCreatedAt() {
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
        verify(repository).createProduct(any());
        assertThat(result.getCreatedAt()).isNotNull();
    }

    @Test
    void createProduct_whenPriceBelowMinimum_shouldThrowInvalidProductPriceException() {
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
    void createProduct_whenSellerDoesNotExist_shouldThrowSellerNotFoundException() {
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