package ca.ulaval.glo2003.api.requests;

import jakarta.validation.constraints.NotBlank;

public class AcceptOfferRequest {
  @NotBlank public String username;
}
