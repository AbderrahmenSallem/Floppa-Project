package ca.ulaval.glo2003.api.responses;

import ca.ulaval.glo2003.entities.Seller;

import java.util.List;

public class SellerResponse {
  public String id;
  public String createdAt;
  public String name;
  public String birthdate;
  public String email;
  public String phoneNumber;
  public String bio;
  public List<ProductResponse> products;

  public static SellerResponse from(Seller seller) {
    SellerResponse r = new SellerResponse();
    r.id = seller.getId();
    r.createdAt = seller.getCreationDate();
    r.name = seller.getName();
    r.birthdate = seller.getBirthdate();
    r.email = seller.getEmail();
    r.phoneNumber = seller.getPhoneNumber();
    r.bio = seller.getBio();
    return r;
  }
}
