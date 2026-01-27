package ca.ulaval.glo2003.application.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class SellerDto {
  @NotBlank public String name;
  @NotNull public String birthdate;
  @NotBlank public String email;
  @NotBlank public String phoneNumber;
  @NotBlank public String bio;
}
