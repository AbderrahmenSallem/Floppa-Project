package ca.ulaval.glo2003.entities;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;

class ProductTest {

  private static final String TITLE = "Laptop";
  private static final String DESCRIPTION = "Gaming laptop";
  private static final double PRICE = 1500.0;
  private static final ProductCategory CATEGORY = ProductCategory.ELECTRONICS;
  private static final String PRODUCT_ID = "product-id-123";
  private static final String SELLER_ID = "seller-id-456";

  private Product product;

  @BeforeEach
  void setUp() {
    product = new Product(TITLE, DESCRIPTION, PRICE, CATEGORY, PRODUCT_ID, SELLER_ID);
  }

  @Test
  void givenProduct_whenCreated_thenCreationTimeIsAfterStartTime() {
    Instant beforeCreation = Instant.now();

    Product newProduct = new Product(TITLE, DESCRIPTION, PRICE, CATEGORY, PRODUCT_ID, SELLER_ID);

    Instant afterCreation = Instant.now();

    assertThat(newProduct.getCreatedAt()).isAtLeast(beforeCreation);
    assertThat(newProduct.getCreatedAt()).isAtMost(afterCreation);
  }

  @Test
  void givenProduct_whenCreated_thenSoldIsFalseByDefault() {
    assertThat(product.isSold()).isFalse();
  }

  @Test
  void givenProduct_whenSettingSoldToTrue_thenSoldIsTrue() {
    product.setSold(true);

    assertThat(product.isSold()).isTrue();
  }
}
