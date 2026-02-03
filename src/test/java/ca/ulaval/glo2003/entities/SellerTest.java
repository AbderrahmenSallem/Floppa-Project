package ca.ulaval.glo2003.entities;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SellerTest {
  private static final String NAME = "SellerA";
  private static final String BIRTHDATE = "1990-01-01";
  private static final String EMAIL = "sellerA@example.com";
  private static final String PHONE = "555-1234";
  private static final String BIO = "Short bio";
  private static final String ID = "seller-id-123";
  private static final String CREATION_DATE = "2024-01-01";

  private Seller seller;

  @BeforeEach
  void setUp() {
    seller = new Seller(NAME, BIRTHDATE, EMAIL, PHONE, BIO, ID, CREATION_DATE);
  }

  @Test
  void getName_returnsName() {
    assertThat(seller.getName()).isEqualTo(NAME);
  }

  @Test
  void getBirthdate_returnsBirthdate() {
    assertThat(seller.getBirthdate()).isEqualTo(BIRTHDATE);
  }

  @Test
  void getEmail_returnsEmail() {
    assertThat(seller.getEmail()).isEqualTo(EMAIL);
  }

  @Test
  void getPhoneNumber_returnsPhoneNumber() {
    assertThat(seller.getPhoneNumber()).isEqualTo(PHONE);
  }

  @Test
  void getBio_returnsBio() {
    assertThat(seller.getBio()).isEqualTo(BIO);
  }

  @Test
  void getId_returnsId() {
    assertThat(seller.getId()).isEqualTo(ID);
  }

  @Test
  void getCreationDate_returnsCreationDate() {
    assertThat(seller.getCreationDate()).isEqualTo(CREATION_DATE);
  }
}
