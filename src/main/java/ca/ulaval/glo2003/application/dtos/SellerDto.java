package ca.ulaval.glo2003.application.dtos;

import ca.ulaval.glo2003.api.requests.CreateSellerRequest;

public class SellerDto {
  public String name;
  public String birthdate;
  public String email;
  public String phoneNumber;
  public String bio;

  public SellerDto(){}

  public SellerDto(CreateSellerRequest request)
  {
    name = request.name;
    birthdate = request.birthdate;
    email = request.email;
    phoneNumber = request.phoneNumber;
    bio = request.bio;
  }
}
