package ca.ulaval.glo2003.application.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;

import ca.ulaval.glo2003.application.dtos.SellerDto;
import ca.ulaval.glo2003.application.validators.SellerValidator;
import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.Seller;
import ca.ulaval.glo2003.entities.exceptions.sellerExceptions.InvalidSellerAgeException;
import ca.ulaval.glo2003.entities.exceptions.sellerExceptions.SellerNotFoundException;
import ca.ulaval.glo2003.infrastructure.repositories.OfferRepository;
import ca.ulaval.glo2003.infrastructure.repositories.ProductRepository;
import ca.ulaval.glo2003.infrastructure.repositories.SellerRepository;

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
public class SellerServiceImplTest {
  @Mock private SellerRepository repository;
  @Mock private ProductRepository productRepository;
  @Mock private OfferRepository offerRepository;
  @Mock private SellerValidator sellerValidator;

  @InjectMocks private SellerServiceImpl service;

  @Test
  void givenValidSeller_whenCreatingSeller_thenRepositoryCreateIsCalled() {
    SellerDto dto = new SellerDto();
    dto.name = "Abdou";
    dto.birthdate = "2004-06-12";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    service.createSeller(dto);
    verify(repository).createSeller(any());
  }

  @Test
  void givenValidSeller_whenCreatingSeller_thenNameIsSet() {
    SellerDto dto = new SellerDto();
    dto.name = "Azerbaijan";
    dto.birthdate = "2004-06-12";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    Seller result = service.createSeller(dto);
    assertThat(result.getName()).isEqualTo(dto.name);
  }

  @Test
  void givenValidSeller_whenCreatingSeller_thenBirthdateIsSet() {
    SellerDto dto = new SellerDto();
    dto.name = "Azerbaijan";
    dto.birthdate = "2004-06-12";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    Seller result = service.createSeller(dto);
    assertThat(result.getBirthdate()).isEqualTo(dto.birthdate);
  }

  @Test
  void givenValidSeller_whenCreatingSeller_thenBioIsSet() {
    SellerDto dto = new SellerDto();
    dto.name = "Azerbaijan";
    dto.birthdate = "2004-06-12";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    Seller result = service.createSeller(dto);
    assertThat(result.getBio()).isEqualTo(dto.bio);
  }

  @Test
  void givenValidSeller_whenCreatingSeller_thenPhoneNumberIsSet() {
    SellerDto dto = new SellerDto();
    dto.name = "Azerbaijan";
    dto.birthdate = "2004-06-12";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    Seller result = service.createSeller(dto);
    assertThat(result.getPhoneNumber()).isEqualTo(dto.phoneNumber);
  }

  @Test
  void givenValidSeller_whenCreatingSeller_thenEmailIsSet() {
    SellerDto dto = new SellerDto();
    dto.name = "Azerbaijan";
    dto.birthdate = "2004-06-12";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    Seller result = service.createSeller(dto);
    assertThat(result.getEmail()).isEqualTo(dto.email);
  }

  @Test
  void givenValidSeller_whenCreatingSeller_thenSellerShouldHaveUniqueId() {
    SellerDto dto = new SellerDto();
    dto.name = "Azerbaijan";
    dto.birthdate = "2004-06-12";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    Seller result = service.createSeller(dto);
    assertThat(result.getId()).isNotEmpty();
  }

  @Test
  void givenValidSeller_whenCreatingSeller_thenSellerShouldHaveCreationDate() {
    SellerDto dto = new SellerDto();
    dto.name = "Azerbaijan";
    dto.birthdate = "2004-06-12";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    Seller result = service.createSeller(dto);
    assertThat(result.getCreationDate()).isNotEmpty();
  }

  @Test
  void givenInvalidSellerAge_whenCreatingSeller_thenThrowInvalidSellerAgeException() {
    SellerDto dto = new SellerDto();
    dto.name = "Alice";
    dto.birthdate = LocalDate.now().minusYears(17).toString();
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    doThrow(new InvalidSellerAgeException("")).when(sellerValidator).ensureValidAge(dto);

    assertThatThrownBy(() -> service.createSeller(dto))
        .isInstanceOf(InvalidSellerAgeException.class);
  }

  @Test
  void givenEmptyBirthDate_whenCreatingSeller_thenSellerShouldBeCreated() {
    SellerDto dto = new SellerDto();
    dto.name = "Alice";
    dto.birthdate = "";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    Seller result = service.createSeller(dto);
    assertThat(result.getName()).isEqualTo(dto.name);
  }

  @Test
  void givenExistingSeller_whenGettingSeller_thenSellerShouldBeReturned() {
    String sellerId = "123";
    Seller expectedSeller =
        new Seller(
            "Alice", "2000-06-12", "alice@mail.com", "1234567890", "Hi", sellerId, "2024-01-30");

    Mockito.when(repository.sellerExists(sellerId)).thenReturn(true);
    Mockito.when(repository.getSellerById(sellerId)).thenReturn(expectedSeller);

    Seller result = service.getSeller(sellerId);
    assertThat(result).isEqualTo(expectedSeller);
  }

  @Test
  void givenNonExistingSeller_whenGettingSeller_thenThrowSellerNotFoundException() {
    String sellerId = "nonexistent";
    Mockito.when(repository.sellerExists(sellerId)).thenReturn(false);
    assertThatThrownBy(() -> service.getSeller(sellerId))
        .isInstanceOf(SellerNotFoundException.class);
  }

  @Test
  void givenSellerId_whenGettingProducts_thenProductsShouldBeReturned() {
    String sellerId = "123";
    List<Product> expectedProducts = new ArrayList<>();

    Mockito.when(productRepository.getProducts(sellerId)).thenReturn(expectedProducts);

    List<Product> result = service.getProducts(sellerId);
    assertThat(result).isEqualTo(expectedProducts);
  }

  @Test
  void givenProductId_whenGettingOffersByProductId_thenOffersShouldBeReturned() {
    String productId = "product-123";
    List<Offer> expectedOffers = new ArrayList<>();

    Mockito.when(offerRepository.getOffersByProductId(productId)).thenReturn(expectedOffers);

    List<Offer> result = service.getOffersByProductId(productId);

    assertThat(result).isEqualTo(expectedOffers);
  }

  @Test
  void givenExistingSeller_whenCheckingSellerExists_thenReturnTrue() {
    String sellerId = "123";
    Mockito.when(repository.sellerExists(sellerId)).thenReturn(true);
    boolean result = service.sellerExists(sellerId);
    assertThat(result).isTrue();
  }

  @Test
  void givenNonExistingSeller_whenCheckingSellerExists_thenReturnFalse() {
    String sellerId = "nonexistent";
    Mockito.when(repository.sellerExists(sellerId)).thenReturn(false);
    boolean result = service.sellerExists(sellerId);
    assertThat(result).isFalse();
  }
}
