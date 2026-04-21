package ca.ulaval.glo2003.infrastructure.repositories.contracts;

import static org.assertj.core.api.Assertions.assertThat;

import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;
import ca.ulaval.glo2003.entities.ProductRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public abstract class AbstractProductRepositoryContractTest {

  private ProductRepository repository;

  protected abstract ProductRepository createRepository();

  @BeforeEach
  void setUpContract() {
    repository = createRepository();
  }

  @Test
  void givenProduct_whenSelling_thenProductBecomesUnavailableForSale() {
    Product product =
        new Product(
            "Phone",
            "Smart phone",
            299.99,
            ProductCategory.ELECTRONICS,
            "product-id-1",
            "seller-id-1");

    repository.createProduct(product);
    repository.sellProduct(product.getId());

    assertThat(repository.productExists(product.getId())).isTrue();
    assertThat(repository.productAvailableForSale(product.getId())).isFalse();
  }
}
