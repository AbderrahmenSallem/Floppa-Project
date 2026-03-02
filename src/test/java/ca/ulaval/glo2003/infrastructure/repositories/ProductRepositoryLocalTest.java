package ca.ulaval.glo2003.infrastructure.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class ProductRepositoryLocalTest {

  private ProductRepositoryLocal repository;

  @BeforeEach
  void setUp() {
    repository = new ProductRepositoryLocal();
  }

  @Test
  void givenProduct_whenCreatingProduct_thenProductExistsReturnsTrue() {
    // Arrange
    Product product =
        new Product(
            "Phone",
            "Smart phone",
            299.99,
            ProductCategory.ELECTRONICS,
            "product-id-1",
            "seller-id-1");

    // Act
    repository.createProduct(product);

    // Assert
    assertThat(repository.productExists(product.getId())).isTrue();
  }

  @Test
  void givenNonExistingProductId_whenCheckingProductExists_thenReturnFalse() {
    // Arrange
    String productId = "nonexistent-id";

    // Act
    boolean result = repository.productExists(productId);

    // Assert
    assertThat(result).isFalse();
  }

  @Test
  void givenProduct_whenCreatingProduct_thenProductCanBeRetrievedBySellerId() {
    // Arrange
    String sellerId = "seller-id-1";
    Product product =
        new Product(
            "Laptop",
            "Gaming laptop",
            1499.99,
            ProductCategory.ELECTRONICS,
            "product-id-2",
            sellerId);

    // Act
    repository.createProduct(product);
    List<Product> result = repository.getProducts(sellerId);

    // Assert
    assertThat(result).containsExactly(product);
  }

  @Test
  void
      givenMultipleProductsWithSameSellerId_whenGettingProducts_thenAllSellerProductsAreReturned() {
    // Arrange
    String sellerId = "seller-id-1";

    Product product1 =
        new Product(
            "Phone", "Smart phone", 299.99, ProductCategory.ELECTRONICS, "product-id-1", sellerId);

    Product product2 =
        new Product(
            "Tablet",
            "Android tablet",
            399.99,
            ProductCategory.ELECTRONICS,
            "product-id-2",
            sellerId);

    // Act
    repository.createProduct(product1);
    repository.createProduct(product2);
    List<Product> result = repository.getProducts(sellerId);

    // Assert
    assertThat(result).containsExactlyInAnyOrder(product1, product2);
  }

  @Test
  void
      givenProductsFromDifferentSellers_whenGettingProducts_thenOnlyRequestedSellerProductsAreReturned() {
    // Arrange
    Product product1 =
        new Product(
            "Phone",
            "Smart phone",
            299.99,
            ProductCategory.ELECTRONICS,
            "product-id-1",
            "seller-id-1");

    Product product2 =
        new Product(
            "Book", "Fantasy novel", 19.99, ProductCategory.FOOD, "product-id-2", "seller-id-2");

    // Act
    repository.createProduct(product1);
    repository.createProduct(product2);
    List<Product> result = repository.getProducts("seller-id-1");

    // Assert
    assertThat(result).containsExactly(product1);
  }

  @Test
  void givenNoProductsForSeller_whenGettingProducts_thenReturnEmptyList() {
    // Arrange
    String sellerId = "seller-with-no-products";

    // Act
    List<Product> result = repository.getProducts(sellerId);

    // Assert
    assertThat(result).isEmpty();
  }

  @Test
  void givenProducts_whenGettingAllProducts_thenReturnAll() {
    Product product1 =
        new Product(
            "Phone",
            "Smart phone",
            299.99,
            ProductCategory.ELECTRONICS,
            "product-id-1",
            "seller-id-1");

    Product product2 =
        new Product(
            "Book", "Fantasy novel", 19.99, ProductCategory.FOOD, "product-id-2", "seller-id-2");

    repository.createProduct(product1);
    repository.createProduct(product2);

    List<Product> result = repository.getProducts();

    assertThat(result).containsExactlyInAnyOrder(product1, product2);
  }
}
