package ca.ulaval.glo2003.infrastructure.repositories.inmemory;

import static org.assertj.core.api.Assertions.assertThat;

import ca.ulaval.glo2003.entities.Seller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SellerRepositoryLocalTest {

  private SellerRepositoryLocal repository;

  @BeforeEach
  void setUp() {
    repository = new SellerRepositoryLocal();
  }

  @Test
  void givenSeller_whenCreatingSeller_thenSellerExistsReturnsTrue() {
    // Arrange
    Seller seller =
        new Seller(
            "Alice",
            "2000-06-12",
            "alice@mail.com",
            "1234567890",
            "Hello",
            "seller-id-1",
            "2024-01-30");

    // Act
    repository.createSeller(seller);

    // Assert
    assertThat(repository.sellerExists(seller.getId())).isTrue();
  }

  @Test
  void givenSeller_whenCreatingSeller_thenSellerCanBeRetrieved() {
    // Arrange
    Seller seller =
        new Seller(
            "Bob", "1998-03-22", "bob@mail.com", "0987654321", "Bio", "seller-id-2", "2024-01-30");

    // Act
    repository.createSeller(seller);
    Seller result = repository.getSellerById(seller.getId());

    // Assert
    assertThat(result).isEqualTo(seller);
  }

  @Test
  void givenNonExistingSellerId_whenCheckingSellerExists_thenReturnFalse() {
    // Arrange
    String sellerId = "nonexistent-id";

    // Act
    boolean result = repository.sellerExists(sellerId);

    // Assert
    assertThat(result).isFalse();
  }

  @Test
  void givenNonExistingSellerId_whenGettingSeller_thenReturnNull() {
    // Arrange
    String sellerId = "nonexistent-id";

    // Act
    Seller result = repository.getSellerById(sellerId);

    // Assert
    assertThat(result).isNull();
  }

  @Test
  void givenTwoDifferentSellers_whenCreatingBoth_thenBothShouldExist() {
    // Arrange
    Seller seller1 =
        new Seller(
            "Alice",
            "2000-06-12",
            "alice@mail.com",
            "1234567890",
            "Bio 1",
            "seller-id-1",
            "2024-01-30");

    Seller seller2 =
        new Seller(
            "Bob",
            "1999-01-10",
            "bob@mail.com",
            "0987654321",
            "Bio 2",
            "seller-id-2",
            "2024-01-30");

    // Act
    repository.createSeller(seller1);
    repository.createSeller(seller2);

    // Assert
    assertThat(repository.sellerExists(seller1.getId())).isTrue();
    assertThat(repository.sellerExists(seller2.getId())).isTrue();
  }
}
