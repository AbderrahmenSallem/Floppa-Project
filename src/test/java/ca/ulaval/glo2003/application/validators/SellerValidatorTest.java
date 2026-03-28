package ca.ulaval.glo2003.application.validators;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import ca.ulaval.glo2003.application.dtos.SellerDto;
import ca.ulaval.glo2003.entities.exceptions.sellerExceptions.InvalidSellerAgeException;
import ca.ulaval.glo2003.entities.exceptions.sellerExceptions.SellerNotFoundException;
import ca.ulaval.glo2003.infrastructure.repositories.SellerRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

@ExtendWith(MockitoExtension.class)
class SellerValidatorTest {

  private static final String VALID_SELLER_ID = "seller-123";
  private static final String UNKNOWN_SELLER_ID = "seller-unknown";
  private static final String ADULT_BIRTHDATE = LocalDate.now().minusYears(20).toString();
  private static final String UNDERAGE_BIRTHDATE = LocalDate.now().minusYears(17).toString();

  @Mock private SellerRepository sellerRepository;

  @InjectMocks private SellerValidator sellerValidator;

  private SellerDto sellerDto;

  @BeforeEach
  void setUp() {
    sellerDto = new SellerDto();
  }

  @Test
  void givenExistingSellerId_whenEnsureSellerExists_thenDoesNotThrow() {
    when(sellerRepository.sellerExists(VALID_SELLER_ID)).thenReturn(true);

    assertDoesNotThrow(() -> sellerValidator.ensureSellerExists(VALID_SELLER_ID));
  }

  @Test
  void givenUnknownSellerId_whenEnsureSellerExists_thenThrowsSellerNotFoundException() {
    when(sellerRepository.sellerExists(UNKNOWN_SELLER_ID)).thenReturn(false);

    assertThrows(
        SellerNotFoundException.class, () -> sellerValidator.ensureSellerExists(UNKNOWN_SELLER_ID));
  }

  @Test
  void givenAdultBirthdate_whenEnsureValidAge_thenDoesNotThrow() {
    sellerDto.birthdate = ADULT_BIRTHDATE;

    assertDoesNotThrow(() -> sellerValidator.ensureValidAge(sellerDto));
  }

  @Test
  void givenUnderageBirthdate_whenEnsureValidAge_thenThrowsInvalidSellerAgeException() {
    sellerDto.birthdate = UNDERAGE_BIRTHDATE;

    assertThrows(InvalidSellerAgeException.class, () -> sellerValidator.ensureValidAge(sellerDto));
  }

  @Test
  void givenNullBirthdate_whenEnsureValidAge_thenDoesNotThrow() {
    sellerDto.birthdate = null;

    assertDoesNotThrow(() -> sellerValidator.ensureValidAge(sellerDto));
  }

  @Test
  void givenEmptyBirthdate_whenEnsureValidAge_thenDoesNotThrow() {
    sellerDto.birthdate = "";

    assertDoesNotThrow(() -> sellerValidator.ensureValidAge(sellerDto));
  }
}
