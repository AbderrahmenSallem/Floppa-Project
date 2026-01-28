package ca.ulaval.glo2003.application.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

import ca.ulaval.glo2003.application.dtos.SellerDto;
import ca.ulaval.glo2003.application.repositories.ISellerRepository;
import ca.ulaval.glo2003.entities.Seller;
import ca.ulaval.glo2003.entities.exceptions.InvalidSellerAgeException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

@ExtendWith(MockitoExtension.class)
public class SellerServiceTest {
  @Mock private ISellerRepository repository;

  @InjectMocks private SellerService service;

  @Test
  void createSeller_whenValidSeller_shouldCreateSeller() {
    // Arrange
    SellerDto dto = new SellerDto();
    dto.name = "Abdou";
    dto.birthdate = "2004-06-12";
    dto.bio = "Yippee";
    dto.email = "supercoolemail@yahoo.com";
    dto.phoneNumber = "1234567890";

    // Act
    Seller result = service.createSeller(dto);

    // Assert
    verify(repository).createSeller(any());
    assertThat(result.getName()).isEqualTo(dto.name);
    assertThat(result.getBirthdate()).isEqualTo(dto.birthdate);
    assertThat(result.getBio()).isEqualTo(dto.bio);
    assertThat(result.getPhoneNumber()).isEqualTo(dto.phoneNumber);
    assertThat(result.getEmail()).isEqualTo(dto.email);
  }

  @Test
  void createSeller_whenValidSeller_shouldHaveUniqueId() {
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
    verify(repository).createSeller(any());
    assertThat(result.getId()).isNotNull().isNotEmpty();
  }

  @Test
  void createSeller_whenValidSeller_shouldHaveCreationDate() {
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
    verify(repository).createSeller(any());
    assertThat(result.getCreationDate()).isNotNull().isNotEmpty();
  }

  @Test
  void createSeller_whenInvalidSellerAge_shouldThrowInvalidSellerAgeException() {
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
  void createSeller_whenBirthDateEmpty_shouldCreateSeller() {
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
    verify(repository).createSeller(any());
    assertThat(result.getName()).isEqualTo(dto.name);
    assertThat(result.getBirthdate()).isEqualTo(dto.birthdate);
    assertThat(result.getBio()).isEqualTo(dto.bio);
    assertThat(result.getPhoneNumber()).isEqualTo(dto.phoneNumber);
    assertThat(result.getEmail()).isEqualTo(dto.email);
  }
}
