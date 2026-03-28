package ca.ulaval.glo2003.application.validators;

import ca.ulaval.glo2003.application.dtos.SellerDto;
import ca.ulaval.glo2003.entities.exceptions.sellerexceptions.InvalidSellerAgeException;

import java.time.LocalDate;

public class SellerValidator {

  private static final int MIN_SELLER_AGE = 18;

  public static void validateCreate(SellerDto dto) {
    if (dto.birthdate == null || dto.birthdate.isEmpty()) {
      return;
    }
    int age = LocalDate.now().getYear() - LocalDate.parse(dto.birthdate).getYear();
    if (age < MIN_SELLER_AGE) {
      throw new InvalidSellerAgeException(
          String.format("Seller must be %s or older", MIN_SELLER_AGE));
    }
  }
}
