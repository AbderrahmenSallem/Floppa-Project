package ca.ulaval.glo2003.api.responses;

import ca.ulaval.glo2003.entities.Seller;

import java.util.List;
import jakarta.json.bind.annotation.JsonbPropertyOrder;

@JsonbPropertyOrder({
        "id",
        "createdAt",
        "name",
        "birthdate",
        "email",
        "phoneNumber",
        "bio",
        "products"
})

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
    SellerResponse response = new SellerResponse();
    response.id = seller.getId();
    response.createdAt = seller.getCreationDate();
    response.name = seller.getName();
    response.birthdate = seller.getBirthdate();
    response.email = seller.getEmail();
    response.phoneNumber = seller.getPhoneNumber();
    response.bio = seller.getBio();
    return response;
  }
}
