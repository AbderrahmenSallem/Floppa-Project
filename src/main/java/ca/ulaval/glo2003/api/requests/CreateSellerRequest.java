package ca.ulaval.glo2003.api.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateSellerRequest {
    @NotBlank
    public String name;
    @NotNull
    public String birthdate;
    @NotBlank
    public String email;
    @NotBlank
    public String phoneNumber;
    @NotBlank
    public String bio;
}
