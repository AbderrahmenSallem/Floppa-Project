package ca.ulaval.glo2003.infrastructure.repositories.contracts;

import static org.assertj.core.api.Assertions.assertThat;

import ca.ulaval.glo2003.entities.Seller;
import ca.ulaval.glo2003.entities.SellerRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public abstract class AbstractSellerRepositoryContractTest {

  private SellerRepository repository;

  protected abstract SellerRepository createRepository();

  @BeforeEach
  void setUpContract() {
    repository = createRepository();
  }

  @Test
  void givenSeller_whenPersisting_thenSellerCanBeReadBack() {
    Seller seller =
        new Seller(
            "Alice",
            "2000-06-12",
            "alice@mail.com",
            "1234567890",
            "Hello",
            "seller-id-1",
            "2024-01-30");

    repository.createSeller(seller);

    assertThat(repository.sellerExists(seller.getId())).isTrue();
    Seller reloaded = repository.getSellerById(seller.getId());
    assertThat(reloaded).isNotNull();
    assertThat(reloaded.getId()).isEqualTo(seller.getId());
    assertThat(reloaded.getEmail()).isEqualTo(seller.getEmail());
  }
}
