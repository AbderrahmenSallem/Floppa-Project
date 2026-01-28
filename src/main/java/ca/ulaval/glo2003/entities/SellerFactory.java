package ca.ulaval.glo2003.entities;

import java.time.LocalDate;

public class SellerFactory {
  public Seller create(
      String name, String birthdate, String email, String phoneNumber, String bio) {
    return new Seller(
        name,
        birthdate,
        email,
        phoneNumber,
        bio,
        IdGenerator.generateGuid(),
        LocalDate.now().toString());
  }
}
