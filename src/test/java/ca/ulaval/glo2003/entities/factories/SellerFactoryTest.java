package ca.ulaval.glo2003.entities.factories;

import static com.google.common.truth.Truth.assertThat;

import ca.ulaval.glo2003.entities.Seller;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

class SellerFactoryTest {

  private static final String NAME = "Alice";
  private static final String BIRTHDATE = "1990-01-01";
  private static final String EMAIL = "alice@example.com";
  private static final String PHONE = "555-1234";
  private static final String BIO = "Short bio";

  @Test
  void givenValidInputs_whenCreateSeller_thenNameIsSet() {
    Seller seller = new SellerFactory().create(NAME, BIRTHDATE, EMAIL, PHONE, BIO);

    assertThat(seller.getName()).isEqualTo(NAME);
  }

  @Test
  void givenValidInputs_whenCreateSeller_thenBirthdateIsSet() {
    Seller seller = new SellerFactory().create(NAME, BIRTHDATE, EMAIL, PHONE, BIO);

    assertThat(seller.getBirthdate()).isEqualTo(BIRTHDATE);
  }

  @Test
  void givenValidInputs_whenCreateSeller_thenEmailIsSet() {
    Seller seller = new SellerFactory().create(NAME, BIRTHDATE, EMAIL, PHONE, BIO);

    assertThat(seller.getEmail()).isEqualTo(EMAIL);
  }

  @Test
  void givenValidInputs_whenCreateSeller_thenPhoneNumberIsSet() {
    Seller seller = new SellerFactory().create(NAME, BIRTHDATE, EMAIL, PHONE, BIO);

    assertThat(seller.getPhoneNumber()).isEqualTo(PHONE);
  }

  @Test
  void givenValidInputs_whenCreateSeller_thenBioIsSet() {
    Seller seller = new SellerFactory().create(NAME, BIRTHDATE, EMAIL, PHONE, BIO);

    assertThat(seller.getBio()).isEqualTo(BIO);
  }

  @Test
  void givenValidInputs_whenCreateSeller_thenIdIsGenerated() {
    Seller seller = new SellerFactory().create(NAME, BIRTHDATE, EMAIL, PHONE, BIO);

    assertThat(seller.getId()).isNotEmpty();
  }

  @Test
  void givenValidInputs_whenCreateSeller_thenCreationDateIsSetToToday() {
    String today = LocalDate.now().toString();

    Seller seller = new SellerFactory().create(NAME, BIRTHDATE, EMAIL, PHONE, BIO);

    assertThat(seller.getCreationDate()).isEqualTo(today);
  }
}
