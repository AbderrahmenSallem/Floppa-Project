package ca.ulaval.glo2003.application.validators;

import ca.ulaval.glo2003.application.dtos.SellerDto;
import ca.ulaval.glo2003.entities.exceptions.sellerexceptions.InvalidSellerAgeException;
import ca.ulaval.glo2003.entities.exceptions.sellerexceptions.SellerNotFoundException;
import ca.ulaval.glo2003.infrastructure.repositories.SellerRepository;

import jakarta.inject.Inject;

import java.time.LocalDate;
import java.time.Period;

public class SellerValidator {

  private static final int MIN_SELLER_AGE = 18;

  @Inject private SellerRepository sellerRepository;

  public void ensureSellerExists(String sellerId) {
    if (!sellerRepository.sellerExists(sellerId)) {
      throw new SellerNotFoundException("Seller with id " + sellerId + " does not exist");
    }
  }

  public void ensureValidAge(SellerDto dto) {
    if (dto.birthdate != null && !dto.birthdate.isEmpty()) {
      LocalDate birthDate = LocalDate.parse(dto.birthdate);
      LocalDate today = LocalDate.now();

      int age = Period.between(birthDate, today).getYears();

      if (age < MIN_SELLER_AGE) {
        throw new InvalidSellerAgeException(
            String.format("Seller must be %s or older", MIN_SELLER_AGE));
      }
    }
  }
}
