package ca.ulaval.glo2003.application.dtos;

public class SellerDto {
  public String name;
  public String birthdate;
  public String email;
  public String phoneNumber;
  public String bio;

  public SellerDto() {}

  public SellerDto(String name, String birthdate, String email, String phoneNumber, String bio) {
    this.name = name;
    this.birthdate = birthdate;
    this.email = email;
    this.phoneNumber = phoneNumber;
    this.bio = bio;
  }
}
