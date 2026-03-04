package ca.ulaval.glo2003.api.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateOfferRequest {
  @NotBlank public String message;
  @NotNull public Double amount;
}
