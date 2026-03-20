package ca.ulaval.glo2003.infrastructure.repositories.inmemory;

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
    Product product =
        new Product(
            "Phone",
            "Smart phone",
            299.99,
            ProductCategory.ELECTRONICS,
            "product-id-1",
            "seller-id-1");

    repository.createProduct(product);

    assertThat(repository.productExists(product.getId())).isTrue();
  }

  @Test
  void givenNonExistingProductId_whenCheckingProductExists_thenReturnFalse() {
    String productId = "nonexistent-id";

    boolean result = repository.productExists(productId);

    assertThat(result).isFalse();
  }

  @Test
  void givenProduct_whenCreatingProduct_thenProductCanBeRetrievedBySellerId() {
    String sellerId = "seller-id-1";
    Product product =
        new Product(
            "Laptop",
            "Gaming laptop",
            1499.99,
            ProductCategory.ELECTRONICS,
            "product-id-2",
            sellerId);

    repository.createProduct(product);
    List<Product> result = repository.getProducts(sellerId);

    assertThat(result).containsExactly(product);
  }

  @Test
  void
      givenMultipleProductsWithSameSellerId_whenGettingProducts_thenAllSellerProductsAreReturned() {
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

    repository.createProduct(product1);
    repository.createProduct(product2);
    List<Product> result = repository.getProducts(sellerId);

    assertThat(result).containsExactlyInAnyOrder(product1, product2);
  }

  @Test
  void
      givenProductsFromDifferentSellers_whenGettingProducts_thenOnlyRequestedSellerProductsAreReturned() {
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
    List<Product> result = repository.getProducts("seller-id-1");

    assertThat(result).containsExactly(product1);
  }

  @Test
  void givenNoProductsForSeller_whenGettingProducts_thenReturnEmptyList() {
    String sellerId = "seller-with-no-products";

    List<Product> result = repository.getProducts(sellerId);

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

  @Test
  void givenAvailableProduct_whenCheckingProductAvailableForSale_thenReturnTrue() {
    Product product =
        new Product(
            "Phone",
            "Smart phone",
            299.99,
            ProductCategory.ELECTRONICS,
            "product-id-1",
            "seller-id-1");

    repository.createProduct(product);

    Boolean result = repository.productAvailableForSale("product-id-1");

    assertThat(result).isTrue();
  }

  @Test
  void givenAvailableProduct_whenSellingProduct_thenProductBecomesUnavailableForSale() {
    Product product =
        new Product(
            "Phone",
            "Smart phone",
            299.99,
            ProductCategory.ELECTRONICS,
            "product-id-1",
            "seller-id-1");

    repository.createProduct(product);

    repository.sellProduct("product-id-1");

    assertThat(repository.productAvailableForSale("product-id-1")).isFalse();
  }
}
