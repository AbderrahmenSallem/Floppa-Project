package ca.ulaval.glo2003.entities;

public class Seller {

  private String name;
  private String birthdate;
  private String email;
  private String phoneNumber;
  private String bio;
  private String id;
  private String creationDate;

  public Seller(
      String name,
      String birthdate,
      String email,
      String phoneNumber,
      String bio,
      String id,
      String creationDate) {
    this.name = name;
    this.birthdate = birthdate;
    this.email = email;
    this.phoneNumber = phoneNumber;
    this.bio = bio;
    this.id = id;
    this.creationDate = creationDate;
  }

  public String getName() {
    return name;
  }

  public String getBirthdate() {
    return birthdate;
  }

  public String getEmail() {
    return email;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public String getBio() {
    return bio;
  }

  public String getId() {
    return id;
  }

  public String getCreationDate() {
    return creationDate;
  }
}
