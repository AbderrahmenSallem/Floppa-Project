package ca.ulaval.glo2003.application.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

import ca.ulaval.glo2003.application.dtos.SellerDto;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.Seller;
import ca.ulaval.glo2003.entities.exceptions.sellerExceptions.InvalidSellerAgeException;
import ca.ulaval.glo2003.entities.exceptions.sellerExceptions.SellerNotFoundException;
import ca.ulaval.glo2003.infrastructure.repositories.IProductRepository;
import ca.ulaval.glo2003.infrastructure.repositories.ISellerRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class SellerServiceTest {
  @Mock private ISellerRepository repository;
  @Mock private IProductRepository productRepository;

  @InjectMocks private SellerService service;

  @Test
  void givenValidSeller_whenCreatingSeller_thenRepositoryCreateIsCalled() {
    // Arrange
    SellerDto dto = new SellerDto();
    dto.name = "Abdou";
    dto.birthdate = "2004-06-12";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    // Act
    service.createSeller(dto);

    // Assert
    verify(repository).createSeller(any());
  }

  @Test
  void givenValidSeller_whenCreatingSeller_thenNameIsSet() {
    // Arrange
    SellerDto dto = new SellerDto();
    dto.name = "Azerbaijan";
    dto.birthdate = "2004-06-12";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    // Act
    Seller result = service.createSeller(dto);

    // Assert
    assertThat(result.getName()).isEqualTo(dto.name);
  }

  @Test
  void givenValidSeller_whenCreatingSeller_thenBirthdateIsSet() {
    // Arrange
    SellerDto dto = new SellerDto();
    dto.name = "Azerbaijan";
    dto.birthdate = "2004-06-12";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    // Act
    Seller result = service.createSeller(dto);

    // Assert
    assertThat(result.getBirthdate()).isEqualTo(dto.birthdate);
  }

  @Test
  void givenValidSeller_whenCreatingSeller_thenBioIsSet() {
    // Arrange
    SellerDto dto = new SellerDto();
    dto.name = "Azerbaijan";
    dto.birthdate = "2004-06-12";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    // Act
    Seller result = service.createSeller(dto);

    // Assert
    assertThat(result.getBio()).isEqualTo(dto.bio);
  }

  @Test
  void givenValidSeller_whenCreatingSeller_thenPhoneNumberIsSet() {
    // Arrange
    SellerDto dto = new SellerDto();
    dto.name = "Azerbaijan";
    dto.birthdate = "2004-06-12";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    // Act
    Seller result = service.createSeller(dto);

    // Assert
    assertThat(result.getPhoneNumber()).isEqualTo(dto.phoneNumber);
  }

  @Test
  void givenValidSeller_whenCreatingSeller_thenEmailIsSet() {
    // Arrange
    SellerDto dto = new SellerDto();
    dto.name = "Azerbaijan";
    dto.birthdate = "2004-06-12";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    // Act
    Seller result = service.createSeller(dto);

    // Assert
    assertThat(result.getEmail()).isEqualTo(dto.email);
  }

  @Test
  void givenValidSeller_whenCreatingSeller_thenSellerShouldHaveUniqueId() {
    // Arrange
    SellerDto dto = new SellerDto();
    dto.name = "Azerbaijan";
    dto.birthdate = "2004-06-12";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    // Act
    Seller result = service.createSeller(dto);

    // Assert
    assertThat(result.getId()).isNotEmpty();
  }

  @Test
  void givenValidSeller_whenCreatingSeller_thenSellerShouldHaveCreationDate() {
    // Arrange
    SellerDto dto = new SellerDto();
    dto.name = "Azerbaijan";
    dto.birthdate = "2004-06-12";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    // Act
    Seller result = service.createSeller(dto);

    // Assert
    assertThat(result.getCreationDate()).isNotEmpty();
  }

  @Test
  void givenInvalidSellerAge_whenCreatingSeller_thenThrowInvalidSellerAgeException() {
    // Arrange
    SellerDto dto = new SellerDto();
    dto.name = "Alice";
    dto.birthdate = LocalDate.now().minusYears(17).toString();
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    // Act & Assert
    assertThatThrownBy(() -> service.createSeller(dto))
        .isInstanceOf(InvalidSellerAgeException.class);
  }

  @Test
  void givenEmptyBirthDate_whenCreatingSeller_thenSellerShouldBeCreated() {
    // Arrange
    SellerDto dto = new SellerDto();
    dto.name = "Alice";
    dto.birthdate = "";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    // Act
    Seller result = service.createSeller(dto);

    // Assert
    assertThat(result.getName()).isEqualTo(dto.name);
  }

  @Test
  void givenExistingSeller_whenGettingSeller_thenSellerShouldBeReturned() {
    // Arrange
    String sellerId = "123";
    Seller expectedSeller =
        new Seller(
            "Alice", "2000-06-12", "alice@mail.com", "1234567890", "Hi", sellerId, "2024-01-30");

    Mockito.when(repository.sellerExists(sellerId)).thenReturn(true);
    Mockito.when(repository.getSellerById(sellerId)).thenReturn(expectedSeller);

    // Act
    Seller result = service.getSeller(sellerId);

    // Assert
    assertThat(result).isEqualTo(expectedSeller);
  }

  @Test
  void givenNonExistingSeller_whenGettingSeller_thenThrowSellerNotFoundException() {
    // Arrange
    String sellerId = "nonexistent";
    Mockito.when(repository.sellerExists(sellerId)).thenReturn(false);

    // Act & Assert
    assertThatThrownBy(() -> service.getSeller(sellerId))
        .isInstanceOf(SellerNotFoundException.class);
  }

  @Test
  void givenSellerId_whenGettingProducts_thenProductsShouldBeReturned() {
    // Arrange
    String sellerId = "123";
    List<Product> expectedProducts = new ArrayList<>();

    Mockito.when(productRepository.getProducts(sellerId)).thenReturn(expectedProducts);

    // Act
    List<Product> result = service.getProducts(sellerId);

    // Assert
    assertThat(result).isEqualTo(expectedProducts);
  }

  @Test
  void givenExistingSeller_whenCheckingSellerExists_thenReturnTrue() {
    // Arrange
    String sellerId = "123";
    Mockito.when(repository.sellerExists(sellerId)).thenReturn(true);

    // Act
    boolean result = service.sellerExists(sellerId);

    // Assert
    assertThat(result).isTrue();
  }

  @Test
  void givenNonExistingSeller_whenCheckingSellerExists_thenReturnFalse() {
    // Arrange
    String sellerId = "nonexistent";
    Mockito.when(repository.sellerExists(sellerId)).thenReturn(false);

    // Act
    boolean result = service.sellerExists(sellerId);

    // Assert
    assertThat(result).isFalse();
  }
}
