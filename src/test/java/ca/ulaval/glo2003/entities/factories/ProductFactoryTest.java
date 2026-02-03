package ca.ulaval.glo2003.entities.factories;

import static com.google.common.truth.Truth.assertThat;

import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;

import org.junit.jupiter.api.Test;

class ProductFactoryTest {

  private static final String TITLE = "Laptop";
  private static final String DESCRIPTION = "Gaming laptop";
  private static final double PRICE = 1500.0;
  private static final ProductCategory CATEGORY = ProductCategory.ELECTRONICS;
  private static final String SELLER_ID = "seller-id-123";

  @Test
  void givenValidInputs_whenCreateProduct_thenTitleIsSet() {
    Product product = ProductFactory.createProduct(TITLE, DESCRIPTION, PRICE, CATEGORY, SELLER_ID);

    assertThat(product.getTitle()).isEqualTo(TITLE);
  }

  @Test
  void givenValidInputs_whenCreateProduct_thenDescriptionIsSet() {
    Product product = ProductFactory.createProduct(TITLE, DESCRIPTION, PRICE, CATEGORY, SELLER_ID);

    assertThat(product.getDescription()).isEqualTo(DESCRIPTION);
  }

  @Test
  void givenValidInputs_whenCreateProduct_thenPriceIsSet() {
    Product product = ProductFactory.createProduct(TITLE, DESCRIPTION, PRICE, CATEGORY, SELLER_ID);

    assertThat(product.getPrice()).isEqualTo(PRICE);
  }

  @Test
  void givenValidInputs_whenCreateProduct_thenCategoryIsSet() {
    Product product = ProductFactory.createProduct(TITLE, DESCRIPTION, PRICE, CATEGORY, SELLER_ID);

    assertThat(product.getCategory()).isEqualTo(CATEGORY);
  }

  @Test
  void givenValidInputs_whenCreateProduct_thenSellerIdIsSet() {
    Product product = ProductFactory.createProduct(TITLE, DESCRIPTION, PRICE, CATEGORY, SELLER_ID);

    assertThat(product.getSellerId()).isEqualTo(SELLER_ID);
  }

  @Test
  void givenValidInputs_whenCreateProduct_thenIdIsGenerated() {
    Product product = ProductFactory.createProduct(TITLE, DESCRIPTION, PRICE, CATEGORY, SELLER_ID);

    assertThat(product.getId()).isNotEmpty();
  }
}
